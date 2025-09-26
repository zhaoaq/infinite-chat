package com.zhaoaq.infinitechat.realtimecommunicationservice.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONUtil;
import com.zhaoaq.infinitechat.realtimecommunicationservice.constants.MessageRcvTypeEnum;
import com.zhaoaq.infinitechat.realtimecommunicationservice.constants.PushTypeEnum;
import com.zhaoaq.infinitechat.realtimecommunicationservice.data.receivemessage.ReceiveMessageRequest;
import com.zhaoaq.infinitechat.realtimecommunicationservice.exception.ServiceException;
import com.zhaoaq.infinitechat.realtimecommunicationservice.model.*;
import com.zhaoaq.infinitechat.realtimecommunicationservice.websocket.ChannelManager;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * @program: InfiniteChat
 * @class: NettyMessageService
 * @description: netty相关实现
 * @author: zhaoaq
 * @create: 2025-09-24 22:35
 **/
@Service
@Slf4j
public class NettyMessageService {
    public void sendPush(PushTypeEnum pushType, Object data, String receiceUserUuid){
        if (pushType == null || data == null || receiceUserUuid == null){
            log.error("推送消息类型、数据、或用户id为空！");
            throw new ServiceException("用户" + receiceUserUuid + "的通道不可用或不活跃，推送消息失败。");
        }
        MessageDTO messageDTO = new MessageDTO();
        messageDTO.setType(pushType.getCode());
        messageDTO.setData(data);

        Channel channel = ChannelManager.getChannelByUserUuid(receiceUserUuid);
        log.info("channel:{}", channel);
        if (channel != null){
            log.info("准备发送消息，channel状态：active={}，id={}, 发送内容：{}",
                    channel.isActive(),
                    channel.id(),
                    JSONUtil.toJsonStr(messageDTO));
            // 创建 WebSocket 帧
            TextWebSocketFrame frame = new TextWebSocketFrame(JSONUtil.toJsonStr(messageDTO));
            // 发送消息并添加监听器来处理发送结果（仅能确认是否在缓冲区）
            channel.writeAndFlush(frame).addListener(new ChannelFutureListener() {
                @Override
                public void operationComplete(ChannelFuture future) throws Exception {
                    if (future.isSuccess()) {
                        log.info("消息发送成功: {}", messageDTO);
                    } else {
                        log.error("消息发送失败: {}", future.cause());
                    }
                }
            });
        }else {
            // 处理用户离线或者通道不可用
            log.warn("用户{}已离线或通道不可用，无法发送消息。", receiceUserUuid);

            // Todo:存储到离线系统
        }
    }
    public void sendMessageToUser(ReceiveMessageRequest message){
        switch (MessageRcvTypeEnum.fromCode(message.getType())){
            case TEXT_MESSAGE:
                // 将message对象中的同名属性复制到textMessage对象中
                TextMessage textMessage = new TextMessage();
                BeanUtils.copyProperties(message,textMessage);
                // 将message.getBody()转换为TextMessageBody对象，将转换后的textBean设置到textMessage的body属性中
                TextMessageBody textBean = BeanUtil.toBean(message.getBody(), TextMessageBody.class);
                textMessage.setBody(textBean);
                log.info("textMessage：{}", textMessage);

                // 取所有需要接收该消息的用户ID列表
                List<Long> textReceiveUserIds = textMessage.getReceiveUserIds();
                textMessage.setReceiveUserIds(null); // 避免在发送给单个用户时携带整个接收者列表（冗余信息），提前将该字段置空
                // 确保消息只发送给当前已连接到服务器的用户，而不是群聊中所有用户。
                for (Long textReceiveUser : textReceiveUserIds){
                    log.info("textReceiveUserId：{}", textReceiveUser);
                    log.info("是否存在管道：{}", ChannelManager.getChannelByUserUuid(textReceiveUser.toString()));
                    // 只向在线用户推送，离线用其他方式处理
                    if (ChannelManager.getChannelByUserUuid(textReceiveUser.toString()) != null){
                        log.info("调用sendPush：{}", textReceiveUser);
                        sendPush(PushTypeEnum.MESSAGE_NOTIFICATION, textMessage, textReceiveUser.toString());
                    }
                }
                break;

                case PICTURE_MESSAGE:
                    PictureMessage pictureMessage = new PictureMessage();
                    BeanUtils.copyProperties(message,pictureMessage);

                    PictureMessageBody pictureBean = BeanUtil.toBean(message.getBody(), PictureMessageBody.class);
                    pictureMessage.setBody(pictureBean);
                    log.info("pictureMessage：{}", pictureMessage);

                    List<Long> pictureReceiveUserIds = pictureMessage.getReceiveUserIds();
                    pictureMessage.setReceiveUserIds(null);
                    for (Long pictureReceiveUser : pictureReceiveUserIds){
                        log.info("textReceiveUserId：{}", pictureReceiveUser);
                        log.info("是否存在管道：{}", ChannelManager.getChannelByUserUuid(pictureReceiveUser.toString()));
                        if (ChannelManager.getChannelByUserUuid(pictureReceiveUser.toString()) != null){
                            log.info("调用sendPush：{}", pictureReceiveUser);
                            sendPush(PushTypeEnum.MESSAGE_NOTIFICATION, pictureMessage, pictureReceiveUser.toString());
                        }
                    }
                    break;

        }
    }
}
