package com.zhaoaq.infinitechat.offlinedatastoreservice.common;

import lombok.Data;

/**
 * @program: InfiniteChat
 * @class: TextMessage
 * @description:继承自 MessageBody，是 MessageBody 的一个具体实现，专门处理文本消息
 * @author: zhaoaq
 * @create: 2025-10-13 17:56
 **/
@Data
public class TextMessage extends MessageBody{
    private TextMessageBody body;

    @Override
    public String toString(){
        return super.toString();
    }
}
