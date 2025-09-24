package com.zhaoaq.infinitechat.authenticationservice.data.user.register;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: RegisterResponse
 * @description: 注册的响应
 * @author: zhaoaq
 * @create: 2025-09-10 17:55
 **/
@Data
@Accessors(chain = true) // 开启链式调用
public class RegisterResponse {
    private String phone;
}
