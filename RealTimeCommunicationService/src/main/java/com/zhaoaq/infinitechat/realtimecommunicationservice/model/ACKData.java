package com.zhaoaq.infinitechat.realtimecommunicationservice.model;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: ACKData
 * @description: ACK的数据结构
 * @author: zhaoaq
 * @create: 2025-09-24 02:38
 **/
@Data
@Accessors(chain = true)
public class ACKData {
    private Long sessionId; // 一个聊天室（两人、多人）。加好友或者加入群中就会创建一个。

    private Long receiveUserUuid; // 接收消息的用户

    private String msgUuid; //
}
