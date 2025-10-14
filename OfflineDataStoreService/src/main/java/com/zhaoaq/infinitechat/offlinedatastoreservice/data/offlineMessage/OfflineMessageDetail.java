package com.zhaoaq.infinitechat.offlinedatastoreservice.data.offlineMessage;

import lombok.Data;

import java.io.Serializable;

/**
 * @program: infinite-chat
 * @class: OfflineMessageDetail
 * @description:用户离线消息详情
 * @author: zhaoaq
 * @create: 2025-10-14 00:07
 **/
@Data
public class OfflineMessageDetail implements Serializable {

    private String avatar;

    private OfflineMessageBody offlineMessageBody;

    private Integer type;

    private String userName;

    private String sendUserId;

    private String messageId;
}
