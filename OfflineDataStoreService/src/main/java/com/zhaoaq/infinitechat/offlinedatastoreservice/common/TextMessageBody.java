package com.zhaoaq.infinitechat.offlinedatastoreservice.common;

import lombok.Data;

/**
 * @program: InfiniteChat
 * @class: TextMessageBody
 * @description:是文本消息的具体内容载体，承载一条文本消息的实际数据
 * @author: zhaoaq
 * @create: 2025-10-13 18:01
 **/
@Data
public class TextMessageBody {
    private String content;
    private Long replyId;
}
