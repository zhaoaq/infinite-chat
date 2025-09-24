package com.zhaoaq.infinitechat.authenticationservice.data.user.loginCode;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: LoginCodeResponse
 * @description: 验证码登录响应类
 * @author: zhaoaq
 * @create: 2025-09-15 16:38
 **/
@Data
@Accessors(chain = true)
public class LoginCodeResponse {
    private String userId;
    private String userName;
    private String avatar;
    private String signature;
    private Integer gender;
    private Integer status;
    private String token;
}
