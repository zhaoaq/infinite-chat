package com.zhaoaq.infinitechat.authenticationservice.data.user.login;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: LoginResponse
 * @description: 登录响应体
 * @author: zhaoaq
 * @create: 2025-09-15 13:25
 **/
@Data
@Accessors(chain = true)
public class LoginResponse {
    private String userId;
    private String userName;
    private String avatar;
    private String signature;
    private Integer gender;
    private Integer status;
    private String token;
}
