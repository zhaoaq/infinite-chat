package com.zhaoaq.infinitechat.realtimecommunicationservice.model;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: PictureMessageBody
 * @description:
 * @author: zhaoaq
 * @create: 2025-09-24 22:52
 **/
@Data
@Accessors(chain = true)
public class PictureMessageBody {
    private Integer size;
    private String url;
    private String replyId;
}
