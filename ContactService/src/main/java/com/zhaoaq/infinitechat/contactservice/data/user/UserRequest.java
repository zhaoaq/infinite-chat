package com.zhaoaq.infinitechat.contactservice.data.user;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: UserRequest
 * @description: 用户请求体
 * @author: zhaoaq
 * @create: 2025-09-28 23:39
 **/
@Data
@Accessors(chain = true)
public class UserRequest {
    private String phone;
}
