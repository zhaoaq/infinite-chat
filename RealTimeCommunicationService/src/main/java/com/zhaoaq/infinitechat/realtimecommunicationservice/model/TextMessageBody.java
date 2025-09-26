package com.zhaoaq.infinitechat.realtimecommunicationservice.model;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: TextMessageBody
 * @description:
 * @author: zhaoaq
 * @create: 2025-09-24 22:53
 **/
@Data
@Accessors(chain = true)
public class TextMessageBody {
    private String content;
    private String replyId;
}
