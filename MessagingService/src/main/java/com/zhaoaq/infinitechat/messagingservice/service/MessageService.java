package com.zhaoaq.infinitechat.messagingservice.service;

import com.zhaoaq.infinitechat.messagingservice.common.Result;
import com.zhaoaq.infinitechat.messagingservice.data.sendMsg.SendMsgRequest;
import com.zhaoaq.infinitechat.messagingservice.data.sendMsg.SendMsgResponse;
import org.springframework.stereotype.Service;

/**
 * @program: InfiniteChat
 * @class: MessageService
 * @description: 消息服务类接口
 * @author: zhaoaq
 * @create: 2025-09-29 01:14
 **/
@Service
public interface MessageService {
    SendMsgResponse sendMessage(SendMsgRequest request) throws Exception;
}
