package com.zhaoaq.infinitechat.authenticationservice.data.user.login;

import lombok.Data;
import lombok.experimental.Accessors;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;

/**
 * @program: InfiniteChat
 * @class: LoginRequest
 * @description: 登录请求体
 * @author: zhaoaq
 * @create: 2025-09-15 13:25
 **/
@Data
@Accessors(chain = true)
public class LoginRequest {
    @NotEmpty(message = "手机号不能为空")
    @Length(min = 11, max = 11, message = "手机号长度应该是11位")
    private String phone;

    @NotEmpty(message = "密码不能为空")
    @Length(min = 6, max = 16, message = "密码应该是6-11位")
    private String password;
}
