package com.zhaoaq.infinitechat.realtimecommunicationservice.model;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: PictureMessage
 * @description: 图片消息
 * @author: zhaoaq
 * @create: 2025-09-24 22:50
 **/
@Data
@Accessors(chain = true)
public class PictureMessage extends Message{
    private PictureMessageBody body;

    @Override
    public String toString() {
        return super.toString();
    }
}
