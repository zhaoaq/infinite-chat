package com.zhaoaq.infinitechat.offlinedatastoreservice.consumer;

import com.zhaoaq.infinitechat.offlinedatastoreservice.constants.kafka.KafkaConstants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

/**
 * @program: InfiniteChat
 * @class: MessageConsumer
 * @description: 消息消费者
 * @author: zhaoaq
 * @create: 2025-10-05 02:28
 **/
@Slf4j
@Service
@RequiredArgsConstructor
public class MessageConsumer {
    @KafkaListener(topics = KafkaConstants.TOPIC, groupId = KafkaConstants.consumerGroupId)
    public void listen(String message) {
        log.info("收到kafka消息：{}",  message);
    }
}
