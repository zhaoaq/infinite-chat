package com.zhaoaq.infinitechat.messagingservice.service.impl;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhaoaq.infinitechat.messagingservice.common.ServiceException;
import com.zhaoaq.infinitechat.messagingservice.constants.BalanceLogType;
import com.zhaoaq.infinitechat.messagingservice.constants.RedPacketConstants;
import com.zhaoaq.infinitechat.messagingservice.constants.RedPacketStatus;
import com.zhaoaq.infinitechat.messagingservice.data.sendMsg.SendMsgRequest;
import com.zhaoaq.infinitechat.messagingservice.data.sendMsg.SendMsgResponse;
import com.zhaoaq.infinitechat.messagingservice.data.sendRedPacket.RedPacketMessageBody;
import com.zhaoaq.infinitechat.messagingservice.data.sendRedPacket.SendRedPacketRequest;
import com.zhaoaq.infinitechat.messagingservice.data.sendRedPacket.SendRedPacketResponse;
import com.zhaoaq.infinitechat.messagingservice.mapper.BalanceLogMapper;
import com.zhaoaq.infinitechat.messagingservice.mapper.RedPacketMapper;
import com.zhaoaq.infinitechat.messagingservice.mapper.UserBalanceMapper;
import com.zhaoaq.infinitechat.messagingservice.model.BalanceLog;
import com.zhaoaq.infinitechat.messagingservice.model.RedPacket;
import com.zhaoaq.infinitechat.messagingservice.model.UserBalance;
import com.zhaoaq.infinitechat.messagingservice.service.MessageService;
import com.zhaoaq.infinitechat.messagingservice.service.RedPacketService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;

/**
 * @program: InfiniteChat
 * @class: RedPacketServiceImpl
 * @description: 红包服务实现类，负责红包的发送和过期处理。
 * @author: zhaoaq
 * @create: 2025-10-02 13:58
 **/
@Slf4j
@Service
public class RedPacketServiceImpl extends ServiceImpl<RedPacketMapper, RedPacket> implements RedPacketService {
    private final UserBalanceMapper userBalanceMapper;
    private final BalanceLogMapper balanceLogMapper;
    private final MessageService messageService;
    private final RedisTemplate<String, Object> redisTemplate;
    private final Snowflake snowflake;

    @Autowired
    public RedPacketServiceImpl(UserBalanceMapper userBalanceMapper,
                                BalanceLogMapper balanceLogMapper,
                                MessageService messageService,
                                RedisTemplate<String, Object> redisTemplate) {
        this.userBalanceMapper = userBalanceMapper;
        this.balanceLogMapper = balanceLogMapper;
        this.messageService = messageService;
        this.redisTemplate = redisTemplate;
        this.snowflake = IdUtil.getSnowflake(
                Integer.parseInt(RedPacketConstants.WORKED_ID.getValue()),
                Integer.parseInt(RedPacketConstants.DATACENTER_ID.getValue())
        );
    }

    /**
     * 发送红包
     *
     * @param request 发送红包请求
     * @return 响应消息
     * @throws ServiceException 服务异常
     */
    @Override
    @Transactional
    public SendRedPacketResponse sendRedPacket(SendRedPacketRequest request) throws ServiceException {
        // 提取红包单独的参数体（body）
        SendRedPacketRequest.Body body = request.getBody();
        validateSendRedPacketRequest(body);

        Long senderId = request.getSendUserId();
        BigDecimal totalAmount = body.getTotalAmount();
        int totalCount = body.getTotalCount();
        int redPacketType = body.getRedPacketType();

        // 检查发送者余额
        deductUserBalance(getUserBalance(senderId), totalAmount);

        // 创建红包记录
        RedPacket redPacket = createRedPacket(senderId, request, body, totalAmount, totalCount, redPacketType);

        // 记录余额变更日志
        createBalanceLog(senderId, totalAmount.negate(), BalanceLogType.SEND_RED_PACKET, redPacket.getRedPacketId());

        // 发送红包消息
        SendRedPacketResponse response = sendRedPacketMessage(request, redPacket);

        // 设置红包剩余个数到Redis
        setRedPacketCountToRedis(redPacket.getRedPacketId(), totalCount);

        return response;
    }

    /**
     * 处理红包过期
     *
     * @param redPacketId 红包ID
     */
    @Override
    @Transactional
    public void handleExpiredRedPacket(Long redPacketId) {
        RedPacket redPacket = getRedPacketById(redPacketId);

        if (redPacket == null || !RedPacketStatus.UNCLAIMED.equals(redPacket.getStatus())) {
            log.info("红包不存在、已被领取完或已过期，红包ID: {}", redPacketId);
            return;
        }

        BigDecimal remainingAmount = redPacket.getRemainingAmount();
        if (remainingAmount.compareTo(BigDecimal.ZERO) > 0) {
            refundRemainingAmount(redPacket);
        }
    }

    /**
     * 验证发送红包请求的参数
     * @param body 请求体
     * @throws ServiceException 参数验证失败
     */
    private void validateSendRedPacketRequest(SendRedPacketRequest.Body body) throws ServiceException {
        if (body == null) {
            throw new ServiceException("请求体不能为空");
        }

        BigDecimal totalAmount = body.getTotalAmount(); // BigDecimal用来计算金融计算精度，红包总数额
        int totalCount = body.getTotalCount(); // 红包个数
        int redPacketType = body.getRedPacketType(); // 红包类型

        if (totalAmount == null || totalAmount.compareTo(RedPacketConstants.MIN_AMOUNT.getBigDecimalValue()) < 0) {
            throw new ServiceException("红包总金额不能低于0.01元");
        }

        BigDecimal maxTotalAmount = RedPacketConstants.MAX_AMOUNT_PER_PACKET.getBigDecimalValue() // 计算总金额
                .multiply(BigDecimal.valueOf(totalCount));
        if (totalAmount.compareTo(maxTotalAmount) > 0) {
            throw new ServiceException("红包总金额超过允许的最大值");
        }

        // 每个红包的金额约束
        BigDecimal minAmountPerPacket = totalAmount.divide(
                BigDecimal.valueOf(totalCount),
                RedPacketConstants.DIVIDE_SCALE.getIntValue(), // 指定小数点后保留位数
                RoundingMode.DOWN // 向下舍入，确保不超出预算
        );
        if (minAmountPerPacket.compareTo(RedPacketConstants.MIN_AMOUNT.getBigDecimalValue()) < 0) {
            throw new ServiceException("单个红包金额不能低于0.01元");
        }
        if (minAmountPerPacket.compareTo(RedPacketConstants.MAX_AMOUNT_PER_PACKET.getBigDecimalValue()) > 0) {
            throw new ServiceException("单个红包金额不能超过200元");
        }

        // // 红包类型约束
        if (!RedPacketConstants.RED_PACKET_TYPE_NORMAL.getIntValue().equals(redPacketType) &&
                !RedPacketConstants.RED_PACKET_TYPE_RANDOM.getIntValue().equals(redPacketType)) {
            throw new ServiceException("无效的红包类型");
        }
    }

    /**
     * 获取用户余额信息
     * @param userId 用户ID
     * @return 用户余额
     * @throws ServiceException 用户余额信息不存在或余额不足
     */
    private UserBalance getUserBalance(Long userId) throws ServiceException {
        UserBalance userBalance = userBalanceMapper.selectById(userId);
        if (userBalance == null) {
            throw new ServiceException("用户余额信息不存在");
        }
        return userBalance;
    }

    /**
     * 扣除用户余额
     * @param userBalance 用户余额
     * @param amount       扣除金额
     * @throws ServiceException 扣减余额失败
     */
    private void deductUserBalance(UserBalance userBalance, BigDecimal amount) throws ServiceException {
        BigDecimal newBalance = userBalance.getBalance().subtract(amount); // subtract对两个 BigDecimal 数值进行减法计算
        if (newBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new ServiceException("余额不足");
        }

        userBalance.setBalance(newBalance);
        int updateCount = userBalanceMapper.updateById(userBalance); // 返回值为 1，表示成功更新了一行数据；返回值为 0，表示没有匹配的记录被更新
        if (updateCount != 1) {
            throw new ServiceException("余额扣减失败");
        }
    }

    /**
     * 创建红包记录
     * @param senderId      发送者ID
     * @param request       发送红包请求
     * @param body          请求体
     * @param totalAmount   红包总金额
     * @param totalCount    红包总个数
     * @param redPacketType 红包类型
     * @return 创建的红包对象
     */
    private RedPacket createRedPacket(Long senderId, SendRedPacketRequest request,
                                      SendRedPacketRequest.Body body,
                                      BigDecimal totalAmount,
                                      int totalCount,
                                      int redPacketType) {
        RedPacket redPacket = new RedPacket();
        redPacket.setRedPacketId(generateId());
        redPacket.setSenderId(senderId);
        redPacket.setSessionId(request.getSessionId());

        // 若红包封面文案是否为空或为null则设置默认祝福语
        String text = body.getRedPacketWrapperText();
        if (text == null || text.trim().isEmpty()) {
            redPacket.setRedPacketWrapperText("恭喜发财，大吉大利");
        }else {
            redPacket.setRedPacketWrapperText(text);
        }

        redPacket.setRedPacketType(redPacketType);
        redPacket.setTotalAmount(totalAmount);
        redPacket.setTotalCount(totalCount);
        redPacket.setRemainingAmount(totalAmount);
        redPacket.setRemainingCount(totalCount);
        redPacket.setStatus(RedPacketStatus.UNCLAIMED.getStatus());
        redPacket.setCreatedAt(LocalDateTime.now());

        this.save(redPacket); // // 将红包记录插入数据库。RedPacketServiceImpl 继承了 ServiceImpl<RedPacketMapper, RedPacket>。
        return redPacket;
    }

    /**
     * 创建余额变更日志
     * @param userId    用户ID
     * @param amount    变更金额
     * @param logType   变更类型
     * @param relatedId 关联ID（如红包ID）
     */
    private void createBalanceLog(Long userId, BigDecimal amount, BalanceLogType logType, Long relatedId) {
        BalanceLog balanceLog = new BalanceLog();
        balanceLog.setBalanceLogId(generateId());
        balanceLog.setUserId(userId);
        balanceLog.setAmount(amount);
        balanceLog.setType(logType.getType());
        balanceLog.setCreatedAt(LocalDateTime.now());
        balanceLog.setRelatedId(relatedId);
        balanceLogMapper.insert(balanceLog); // 这个插入数据库依赖的是mapper
    }

    /**
     * 发送红包消息
     *
     * @param request    发送红包请求
     * @param redPacket  红包对象
     * @return 响应消息
     * @throws ServiceException 发送消息失败
     */
    private SendRedPacketResponse sendRedPacketMessage(SendRedPacketRequest request, RedPacket redPacket) throws ServiceException {
        SendMsgRequest sendMsgRequest = new SendMsgRequest();
        BeanUtils.copyProperties(request, sendMsgRequest);

        RedPacketMessageBody redPacketMessageBody = new RedPacketMessageBody();
        redPacketMessageBody.setContent(String.valueOf(redPacket.getRedPacketId()));
        redPacketMessageBody.setRedPacketWrapperText(redPacket.getRedPacketWrapperText());
        sendMsgRequest.setBody(redPacketMessageBody);

        try {
            SendMsgResponse sendMsgResponse = messageService.sendMessage(sendMsgRequest);
            SendRedPacketResponse sendRedPacketResponse = new SendRedPacketResponse(); // 发红包，获得响应。
            BeanUtils.copyProperties(sendMsgResponse, sendRedPacketResponse);
            return sendRedPacketResponse;
        } catch (Exception e) {
            log.error("发送红包消息失败，红包ID: {}", redPacket.getRedPacketId(), e);
            throw new ServiceException("发送红包消息失败");
        }
    }

    /**
     * 将红包剩余个数设置到 Redis
     *
     * @param redPacketId 红包ID
     * @param totalCount  红包总个数
     */
    private void setRedPacketCountToRedis(Long redPacketId, int totalCount) {
        String redisKey = RedPacketConstants.RED_PACKET_KEY_PREFIX.getValue() + redPacketId;
        redisTemplate.opsForValue().set(redisKey, totalCount, Duration.ofHours(RedPacketConstants.RED_PACKET_EXPIRE_HOURS.getIntValue()));
    }

    /**
     * 生成雪花ID
     *
     * @return 唯一ID
     */
    private Long generateId() {
        return snowflake.nextId();
    }

    /**
     * 获取红包记录
     *
     * @param redPacketId 红包ID
     * @return 红包对象
     */
    private RedPacket getRedPacketById(Long redPacketId) {
        return this.getById(redPacketId);
    }

    /**
     * 退还红包剩余金额并更新红包状态
     *
     * @param redPacket 红包对象
     * @throws ServiceException 退还余额失败
     */
    private void refundRemainingAmount(RedPacket redPacket) throws ServiceException {
        Long senderId = redPacket.getSenderId();
        BigDecimal remainingAmount = redPacket.getRemainingAmount();

        UserBalance userBalance = userBalanceMapper.selectById(senderId);
        if (userBalance != null) {
            userBalance.setBalance(userBalance.getBalance().add(remainingAmount));
            int updateCount = userBalanceMapper.updateById(userBalance);
            if (updateCount != 1) {
                throw new ServiceException("退还余额失败");
            }

            // 记录余额变更日志
            createBalanceLog(senderId, remainingAmount, BalanceLogType.REFUND_RED_PACKET, redPacket.getRedPacketId());
        }

        // 更新红包状态为已过期
        redPacket.setStatus(RedPacketStatus.EXPIRED.getStatus());
        this.updateById(redPacket);
    }
}
