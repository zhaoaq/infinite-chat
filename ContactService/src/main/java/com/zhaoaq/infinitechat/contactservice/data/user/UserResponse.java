package com.zhaoaq.infinitechat.contactservice.data.user;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: UserResponse
 * @description: 用户响应体
 * @author: zhaoaq
 * @create: 2025-09-28 23:34
 **/
@Data
@Accessors(chain = true)
public class UserResponse {
    private Long userUuid;

    private String nickname;

    private String avatar;

    private String email;

    private String phone;

    private String signature;

    private Integer gender;

    private Integer status;

    private String sessionId;
}
