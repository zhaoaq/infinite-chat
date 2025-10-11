package com.zhaoaq.infinitechat.messagingservice.utils;

import com.zhaoaq.infinitechat.messagingservice.constants.RedPacketConstants;
import com.zhaoaq.infinitechat.messagingservice.service.RedPacketService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.stereotype.Service;

/**
 * @program: InfiniteChat
 * @class: RedPacketExpireListener
 * @description: 监听redis中所有过期的key
 * @author: zhaoaq
 * @create: 2025-10-04 02:43
 **/
//  当Redis中的key过期时，Redis会发布一个过期事件
//  这个事件通过Redis的发布/订阅机制发送
//  订阅了特定频道的监听器会收到这个事件通知
@Service
@Slf4j
public class RedPacketExpireListener implements MessageListener {
    @Autowired
    private RedPacketService redPacketService;

    @Override
    public void onMessage(Message message, byte[] pattern) {
        String expiredKey = message.toString();

        log.info("得到过期的key：" + expiredKey);
        // 如果是以规定的前缀开头
        if (expiredKey.startsWith(RedPacketConstants.RED_PACKET_KEY_PREFIX.getValue())){
            String substring = expiredKey.substring(RedPacketConstants.RED_PACKET_KEY_PREFIX.getValue().length());
            long redPacketID = Long.parseLong(substring);

            log.info("得到过期红包ID：" + redPacketID);

            try{
                redPacketService.handleExpiredRedPacket(redPacketID);
            }catch (Exception e){
                throw new RuntimeException(e);
            }
        }
    }
}
