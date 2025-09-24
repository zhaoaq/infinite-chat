package com.zhaoaq.infinitechat.authenticationservice.data.user.register;

import lombok.Data;

/**
 * @program: InfiniteChat
 * @class: RegisterRequest
 * @description: 注册的请求
 * @author: zhaoaq
 * @create: 2025-09-10 17:55
 **/
@Data
public class RegisterRequest {
    private String phone;
    private String password;
    private String code;
}
