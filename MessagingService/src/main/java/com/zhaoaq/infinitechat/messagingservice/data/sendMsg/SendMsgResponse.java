package com.zhaoaq.infinitechat.messagingservice.data.sendMsg;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: SendMsgResponse
 * @description: 发送信息响应体
 * @author: zhaoaq
 * @create: 2025-09-29 00:26
 **/
@Data
@Accessors(chain = true)
public class SendMsgResponse {

    private Long sessionId;

    private Integer sessionType;

    private Integer Type;

    private Long messageId;

    private Object body;

    private String createdAt;
}
