package com.zhaoaq.infinitechat.messagingservice.data.sendRedPacket;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: SendRedPacketResponse
 * @description: 发送红包响应体
 * @author: zhaoaq
 * @create: 2025-10-02 13:40
 **/
@Data
@Accessors(chain = true)
public class SendRedPacketResponse {
    private String sessionId;

    private Integer sessionType;

    private Integer type;

    private Long messageId;

    private Object body;

    private String createdAt;
}
