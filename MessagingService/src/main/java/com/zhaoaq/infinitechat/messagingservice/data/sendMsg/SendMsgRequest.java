package com.zhaoaq.infinitechat.messagingservice.data.sendMsg;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: SendMsgRequest
 * @description: 发送消息请求体
 * @author: zhaoaq
 * @create: 2025-09-29 00:20
 **/
@Data
@Accessors(chain = true)
public class SendMsgRequest {

    private Long sessionId;

    private Long sendUserId;

    private Integer sessionType;

    private Integer Type;

    private Long receiveUserId;

    private Object body;
}
