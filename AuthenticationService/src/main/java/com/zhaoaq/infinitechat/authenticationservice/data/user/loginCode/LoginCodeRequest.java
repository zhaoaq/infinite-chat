package com.zhaoaq.infinitechat.authenticationservice.data.user.loginCode;

import lombok.Data;
import lombok.experimental.Accessors;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;

/**
 * @program: InfiniteChat
 * @class: LoginCodeRequest
 * @description: 验证码登录请求类
 * @author: zhaoaq
 * @create: 2025-09-15 16:39
 **/
@Data
@Accessors(chain = true)
public class LoginCodeRequest {
    @NotEmpty(message = "手机号不能为空")
    @Length(min = 11, max = 11, message = "手机号长度应该是11位")
    private String phone;

    @NotEmpty(message = "验证码不能为空")
    @Length(min = 6, max = 6, message = "验证码应该是6-11位")
    private String code;
}
