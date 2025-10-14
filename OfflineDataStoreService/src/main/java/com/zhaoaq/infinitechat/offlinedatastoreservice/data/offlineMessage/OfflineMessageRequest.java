package com.zhaoaq.infinitechat.offlinedatastoreservice.data.offlineMessage;

import lombok.Data;
import lombok.experimental.Accessors;
import javax.validation.constraints.NotEmpty;

/**
 * @program: infinite-chat
 * @class: OfflineMessageRequest
 * @description:离线消息请求体
 * @author: zhaoaq
 * @create: 2025-10-13 23:54
 **/
@Data
@Accessors(chain = true)
public class OfflineMessageRequest {
    @NotEmpty(message = "用户 ID 不能为空")
    private Long userId;

    @NotEmpty(message = "时间不能为空")
    private String time;
}
