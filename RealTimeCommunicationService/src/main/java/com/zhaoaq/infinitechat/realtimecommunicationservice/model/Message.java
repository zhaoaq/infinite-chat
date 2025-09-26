package com.zhaoaq.infinitechat.realtimecommunicationservice.model;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @program: InfiniteChat
 * @class: Message
 * @description: 消息类
 * @author: zhaoaq
 * @create: 2025-09-25 20:00
 **/
@Data
@Accessors(chain = true)
public class Message {
    protected String sessionId;

    protected List<Long> receiveUserIds;

    protected String sendUserId;

    protected String avatar;

    protected String userName;

    protected Integer type;

    protected String messageId;

    protected Integer sessionType;

    protected String sessionName;

    protected String sessionAvatar;

    protected String createdAt;

    protected Object body;
}
