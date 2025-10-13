package com.zhaoaq.infinitechat.offlinedatastoreservice.common;

import lombok.Data;

/**
 * @program: InfiniteChat
 * @class: TextMessageBody
 * @description:
 * @author: zhaoaq
 * @create: 2025-10-13 18:01
 **/
@Data
public class TextMessageBody {
    private String content;
    private Long replyId;
}
