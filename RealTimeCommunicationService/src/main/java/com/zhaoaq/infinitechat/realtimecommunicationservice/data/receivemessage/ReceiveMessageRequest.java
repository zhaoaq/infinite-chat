package com.zhaoaq.infinitechat.realtimecommunicationservice.data.receivemessage;

import lombok.Data;
import lombok.experimental.Accessors;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * @program: InfiniteChat
 * @class: ReceiveMessageRequest
 * @description: 接受消息请求体
 * @author: zhaoaq
 * @create: 2025-09-24 21:33
 **/
@Data
@Accessors(chain = true)
// 根据接口
public class ReceiveMessageRequest {

    // @NotEmpty(message = "接收用户ID不能为空")
    // @Length(min = 1, message = "接收用户列表不能为空")
    private List<Long> receiveUserIds;

    // @NotEmpty(message = "发送着ID不能为空")
    private String sendUserId;

    // @NotEmpty(message = "会话id不能为空")
    private String sessionId; // 会话，给前端看的

    private String avatar;

    private String userName;

    // @NotEmpty(message = "交易类型不能为空")
    private Integer type;

    private String messageId;

    private Integer sessionType;

    private String sessionName;

    private String sessionAvatar; // 群聊头像

    private String createdAt;

    private Object body;
}
