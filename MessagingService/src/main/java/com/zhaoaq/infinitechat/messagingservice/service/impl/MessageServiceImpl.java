package com.zhaoaq.infinitechat.messagingservice.service.impl;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhaoaq.infinitechat.messagingservice.common.Result;
import com.zhaoaq.infinitechat.messagingservice.common.ServiceException;
import com.zhaoaq.infinitechat.messagingservice.constants.ConfigEnum;
import com.zhaoaq.infinitechat.messagingservice.constants.SessionType;
import com.zhaoaq.infinitechat.messagingservice.constants.UserConstants;
import com.zhaoaq.infinitechat.messagingservice.data.sendMsg.AppMessage;
import com.zhaoaq.infinitechat.messagingservice.data.sendMsg.KafkaMsgVO;
import com.zhaoaq.infinitechat.messagingservice.data.sendMsg.SendMsgRequest;
import com.zhaoaq.infinitechat.messagingservice.data.sendMsg.SendMsgResponse;
import com.zhaoaq.infinitechat.messagingservice.mapper.FriendMapper;
import com.zhaoaq.infinitechat.messagingservice.mapper.MessageMapper;
import com.zhaoaq.infinitechat.messagingservice.model.Friend;
import com.zhaoaq.infinitechat.messagingservice.model.Message;
import com.zhaoaq.infinitechat.messagingservice.model.Session;
import com.zhaoaq.infinitechat.messagingservice.model.User;
import com.zhaoaq.infinitechat.messagingservice.service.MessageService;
import com.zhaoaq.infinitechat.messagingservice.service.SessionService;
import com.zhaoaq.infinitechat.messagingservice.service.UserService;
import com.zhaoaq.infinitechat.messagingservice.service.UserSessionService;
import lombok.extern.slf4j.Slf4j;

import okhttp3.*;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import sun.rmi.server.ActivatableRef;


import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * @program: InfiniteChat
 * @class: MessageServiceImpl
 * @description: 消息服务实现类
 * @author: zhaoaq
 * @create: 2025-09-29 01:15
 **/
@Slf4j
@Service
public class MessageServiceImpl extends ServiceImpl<MessageMapper, Message> implements MessageService {

    private static final int STATUS_ACTIVE = 1;

    private static final String DEFAULT_SESSION_AVATAR = "http://47.115.130.44/img/avatar/IM_GROUP.jpg";

    private static final String TIME_ZONE_SHANGHAI = "Asia/Shanghai";

    private final UserService userService;

    private final FriendMapper friendMapper;

    private final DiscoveryClient discoveryClient;

    private final UserSessionService userSessionService;

    private final SessionService sessionService;

    private final RedisTemplate<String, String> redisTemplate;

    private final OkHttpClient httpClient = new OkHttpClient();

    private final ThreadPoolExecutor groupMessageExecutor;

    private final KafkaTemplate<String, String> kafkaTemplate;

    private static final int CORE_POOL_SIZE = 5;
    private static final int MAX_POOL_SIZE = 10;
    private static final long KEEP_ALIVE_TIME = 60L; // 60秒
    private static final int QUEUE_CAPACITY = 100;

    public MessageServiceImpl(UserService userService,
                              FriendMapper friendMapper,
                              DiscoveryClient discoveryClient,
                              UserSessionService userSessionService,
                              SessionService sessionService,
                              RedisTemplate<String, String> redisTemplate, KafkaTemplate<String, String> kafkaTemplate) {
        this.userService = userService;
        this.friendMapper = friendMapper;
        this.discoveryClient = discoveryClient;
        this.userSessionService = userSessionService;
        this.sessionService = sessionService;
        this.redisTemplate = redisTemplate;
        this.kafkaTemplate = kafkaTemplate;
        this.groupMessageExecutor = new ThreadPoolExecutor(
                CORE_POOL_SIZE, // 核心线程数
                MAX_POOL_SIZE, // 最大线程数
                KEEP_ALIVE_TIME, // 线程空闲时间
                TimeUnit.SECONDS, // 时间单位
                new LinkedBlockingQueue<>(QUEUE_CAPACITY),
                new ThreadPoolExecutor.CallerRunsPolicy()
        );
    }

    @Override
    public SendMsgResponse sendMessage(SendMsgRequest request) throws Exception {
        // 1. 校验用户是否真实存在
        validateSender(request.getSendUserId());
        // 2. 判断是单聊还是群聊，群聊需要获取群内成员名单,校验好友关系
        List<Long> receiveUserIds = getReceiveUserIds(request);
        validateReceiveUserIds(receiveUserIds);
        // 3.构建消息
        AppMessage appMessage = buildAppMessage(request, receiveUserIds);
        Long messageId = generateMessageId();
        Date createdAt = new Date();
        appMessage.setMessageId(messageId);
        appMessage.setCreatedAt(formatDate(createdAt));

        // TODO: 发送到kafka
        // TODO: 转发到RealTimeCommunicationService
        sendKafkaMessage(request, request.getSendUserId(), messageId, createdAt);
        // 4. 通过redis查询接受者的netty服务在哪, 并发消息
        sendRealTimeMessage(request, appMessage, createdAt);

        return buildResponseMsgVo(appMessage);
    }

    // 发消息到kafka
    private void sendKafkaMessage(SendMsgRequest sendMsgRequest, Long sendUserId, Long messageId, Date createdAt){
        KafkaMsgVO kafkaMsgVO = new KafkaMsgVO();
        BeanUtils.copyProperties(sendMsgRequest, kafkaMsgVO);
        kafkaMsgVO.setMessageId(messageId)
                .setCreateAt(createdAt);

        String kafkaJSON = JSON.toJSONString(kafkaMsgVO);
        log.info("发送kafka消息：{}", kafkaJSON);
        // sendMsgRequest.getSessionId().toString()是key
        // 为什么？确保消息的有序性，如果一个群聊的消息发到不同的part，会导致消息乱序，因为消费者消费的是不确定先来的一定先插入的
        // 发到同一个part，所以要设置key。这样存入数据库的顺序就是确定的了
        kafkaTemplate.send(ConfigEnum.KAFKA_TOPICS.getValue(), sendMsgRequest.getSessionId().toString(), kafkaJSON)
                .addCallback(result -> log.info("Kafka消息发送成功: {}", result.getRecordMetadata()),
                        ex -> log.error("Kafka消息发送失败: {}", ex.getMessage()));

    }

    private void sendRealTimeMessage(SendMsgRequest sendMsgRequest, AppMessage appMessage, Date createdAt) {
        log.info("发送消息开始: {}", appMessage);
        String json = JSON.toJSONString(appMessage);
        String nettyServerIP = redisTemplate.opsForValue().get(UserConstants.USER_SESSION + sendMsgRequest.getSendUserId().toString());
        RequestBody requestBody = RequestBody.create(
                MediaType.parse("application/json"), json);// 使用 OkHttp 的 RequestBody.create() 方法创建请求体。

        List<ServiceInstance> instances = discoveryClient.getInstances("RealTimeCommunicationService");
        if (instances.isEmpty()){
            throw new ServiceException("没有可用的RealTimeCommunicationService实例");
        }

        // 判断用单聊发送还是群聊
        if (sendMsgRequest.getSessionType() == SessionType.SINGLE.getValue()){
            sendSingleMessage(sendMsgRequest, requestBody, nettyServerIP);
        } else {
            sendGroupMessage(instances, requestBody, nettyServerIP);
        }
    }

    // 发送单聊，和群聊保持一致，线程池统一处理
    private void sendSingleMessage(SendMsgRequest sendMsgRequest, RequestBody requestBody, String nettyServerIP){
        String receiveUserId = String.valueOf(sendMsgRequest.getReceiveUserId());
        try{
            if (nettyServerIP != null){
                Request request = new Request.Builder()
                        .url("http://" + nettyServerIP + ":8083" + ConfigEnum.MSG_URL.getValue())
                        .post(requestBody)
                        .build();
                executeHttpRequest(request);
            } else {
                log.info("接受者{}已下线", receiveUserId);
            }
        } catch (IOException e) {
            log.error("发送消息失败: {}", e.getMessage());
            throw new ServiceException("发送单聊消息失败");
        }
    }

    // 发送群聊
    private void sendGroupMessage(List<ServiceInstance> instances, RequestBody requestBody, String token) {
        for (ServiceInstance instance : instances) {
            groupMessageExecutor.submit(() -> {
                String url = instance.getUri().toString();
                Request request = new Request.Builder()
                        .url(url + ConfigEnum.MSG_URL.getValue())
                        .post(requestBody)
                        .addHeader("Authorization", token)
                        .build();
                try {
                    executeHttpRequest(request);
                    log.info("成功发送群聊消息到 {}", url);
                } catch (Exception e) {
                    log.error("发送群聊消息到 {} 失败: {}", url, e.getMessage());
                    // 根据需求，可以在此处添加重试机制或其他错误处理逻辑
                }
            });
        }
    }

    private SendMsgResponse buildResponseMsgVo(AppMessage appMessage) {
        SendMsgResponse responseMsgVo = new SendMsgResponse();
        BeanUtils.copyProperties(appMessage, responseMsgVo);
        responseMsgVo.setSessionId(appMessage.getSessionId());
        responseMsgVo.setCreatedAt(appMessage.getCreatedAt());
        return responseMsgVo;
    }

    private void executeHttpRequest(Request request) throws IOException{
        try(Response response = httpClient.newCall(request).execute()){
            if (!response.isSuccessful()){
                throw new IOException("HTTP请求失败: " + response);
            }
            ResponseBody responseBody = response.body();
            if (responseBody != null){
                String responseString = responseBody.string();
                log.info("HTTP请求成功: {}", responseString);
            }
        }
    }

    // 组装消息
    private AppMessage buildAppMessage(SendMsgRequest sendMsgRequest, List<Long> receiveUserIds){
        // 把接受的请求体中的东西处理后放到appMessage中
        AppMessage appMessage = new AppMessage();
        BeanUtils.copyProperties(sendMsgRequest, appMessage);
        appMessage.setBody(sendMsgRequest.getBody());
        appMessage.setReceiveUserIds(receiveUserIds);

        // 获得发送者的头像和名字
        User sendUser = userService.getById(sendMsgRequest.getSendUserId());
        appMessage.setAvatar(sendUser.getAvatar());
        appMessage.setUserName(sendUser.getUserName());

        Session session = sessionService.getById(sendMsgRequest.getSessionId());

        if (appMessage.getSessionType() == SessionType.SINGLE.getValue()){
            // 单聊不设置群头像和群名
            appMessage.setSessionName(null);
            appMessage.setSessionAvatar(null);
        } else {
            appMessage.setSessionName(session.getName());
            appMessage.setSessionAvatar(DEFAULT_SESSION_AVATAR);
        }

        log.info("AppMessage：{}", appMessage);
        return appMessage;
    }

    // 验证接受者列表
    private void validateReceiveUserIds(List<Long> receiveUserIds) {
        if (receiveUserIds == null || receiveUserIds.isEmpty()) {
            throw new ServiceException("接收者列表不能为空");
        }
    }

    // 验证是否是发送者
    private void validateSender(Long sendUserId){
        User sendUser = userService.getById(sendUserId);
        log.info("发送者状态：{}", sendUserId);
        if (sendUser == null || sendUser.getStatus() != STATUS_ACTIVE){
            throw new ServiceException("发送者状态异常");
        }
    }

    // 获取消息接受者的id列表
    private List<Long> getReceiveUserIds(SendMsgRequest sendMsgRequest){
        List<Long> receiveUserIds = new ArrayList<>(); // 接受者id列表
        int sessionType = sendMsgRequest.getSessionType();

        if (sessionType == SessionType.SINGLE.getValue()){
            Long receiveUserId = sendMsgRequest.getReceiveUserId();
            receiveUserIds.add(receiveUserId);
            validateSingleSession(sendMsgRequest.getSendUserId(), receiveUserId);
        } else {
            receiveUserIds.addAll(userSessionService.getUserIdsBySessionId(sendMsgRequest.getSessionId()));
            log.info("群聊接受者列表: {}", sendMsgRequest.getReceiveUserId());
            boolean removed = receiveUserIds.remove(sendMsgRequest.getSendUserId());
            if (removed){
                log.info("移除发送者后的接受者列表：{}", receiveUserIds);
            } else {
                throw new ServiceException("发送者不在群聊内");

            }
        }
        return receiveUserIds;
    }

    // 校验是否是单聊
    private void validateSingleSession(Long sendUserId, Long receiveUserId){
        // 看看数据库里有没有这个接受者
        User receiveUser = userService.getById(receiveUserId);
        if (receiveUser == null || receiveUser.getStatus() != STATUS_ACTIVE){
            throw new ServiceException("接受者" + receiveUserId + "状态异常");
        }

        Friend friend = friendMapper.selectFriendship(sendUserId, receiveUserId);
        log.info("发送者ID：{}, 接受者ID: {}", sendUserId, receiveUserId);
        if (friend == null || friend.getStatus() != STATUS_ACTIVE){
            throw new ServiceException("发送者" + sendUserId + "和接受者" + receiveUserId + "不是好友关系");
        }
    }

    // 雪花算法生成消息id
    private Long generateMessageId(){
        Snowflake snowflake = IdUtil.getSnowflake(
                Integer.parseInt(ConfigEnum.WORKED_ID.getValue()),
                Integer.parseInt(ConfigEnum.DATACENTER_ID.getValue())
        );
        return snowflake.nextId();
    }

    // 时间格式化
    private String formatDate(Date date){
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        formatter.setTimeZone(TimeZone.getTimeZone(TIME_ZONE_SHANGHAI));
        return formatter.format(date);
    }
}
