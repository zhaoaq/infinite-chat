package com.zhaoaq.infinitechat.realtimecommunicationservice.model;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: TextMessage
 * @description: 文本消息
 * @author: zhaoaq
 * @create: 2025-09-24 22:50
 **/
@Data
@Accessors(chain = true)
public class TextMessage extends Message {
    private TextMessageBody body;

    @Override
    public String toString(){
        return super.toString();
    }

}
