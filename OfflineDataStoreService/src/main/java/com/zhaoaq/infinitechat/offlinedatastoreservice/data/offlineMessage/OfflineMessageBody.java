package com.zhaoaq.infinitechat.offlinedatastoreservice.data.offlineMessage;

import lombok.Data;

import java.io.Serializable;

/**
 * @program: infinite-chat
 * @class: OfflineMessageBody
 * @description:普通消息详情
 * @author: zhaoaq
 * @create: 2025-10-14 00:08
 **/
@Data
public class OfflineMessageBody implements Serializable {
    private String content;

    private String createdAt;

    private String replyId;
}
