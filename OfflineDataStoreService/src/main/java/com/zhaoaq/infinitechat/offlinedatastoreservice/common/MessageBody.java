package com.zhaoaq.infinitechat.offlinedatastoreservice.common;

import com.alibaba.fastjson.annotation.JSONType;
import lombok.Data;

/**
 * @program: InfiniteChat
 * @class: MessageBody
 * @description:被设计为其他具体消息类型的基类
 * @author: zhaoaq
 * @create: 2025-10-13 17:57
 **/
@Data
@JSONType(orders = {"receiveUserId", "sendUserId",
        "sessionId", "sessionType", "type", "body"}) // 控制JSON序列化时字段的顺序
public class MessageBody {
    protected Long receiveUserId;
    protected Long sendUserId;
    protected Long sessionId;
    protected Long messageId;
    protected Integer type;
    protected Integer sessionType;
    protected Object body;
}

