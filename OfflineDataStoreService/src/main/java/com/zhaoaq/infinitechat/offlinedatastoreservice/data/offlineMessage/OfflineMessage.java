package com.zhaoaq.infinitechat.offlinedatastoreservice.data.offlineMessage;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @program: infinite-chat
 * @class: OfflineMessage
 * @description: 群聊离线消息
 * @author: zhaoaq
 * @create: 2025-10-14 00:06
 **/
@Data
public class OfflineMessage implements Serializable {
    private Long total;

    private String sessionId;

    private String sessionName;

    private String sessionAvatar;

    private Integer sessionType;

    private List<OfflineMessageDetail> offlineMessageDetails;
}
