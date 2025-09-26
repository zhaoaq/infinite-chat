package com.zhaoaq.infinitechat.realtimecommunicationservice.service.impl;

import com.zhaoaq.infinitechat.realtimecommunicationservice.data.receivemessage.ReceiveMessageRequest;
import com.zhaoaq.infinitechat.realtimecommunicationservice.data.receivemessage.ReceiveMessageResponse;
import com.zhaoaq.infinitechat.realtimecommunicationservice.service.RcvMsgService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @program: InfiniteChat
 * @class: RcvMsgServiceImpl
 * @description: 接受消息实现类
 * @author: zhaoaq
 * @create: 2025-09-24 22:21
 **/
@Service
@Slf4j
public class RcvMsgServiceImpl implements RcvMsgService {
    @Autowired
    private NettyMessageService nettyMessageService;
    @Override
    public ReceiveMessageResponse receiveMessage(ReceiveMessageRequest request) {
        nettyMessageService.sendMessageToUser(request);
        return new ReceiveMessageResponse();
    }
}
