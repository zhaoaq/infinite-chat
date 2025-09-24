package com.zhaoaq.infinitechat.authenticationservice.constants.common.user;

/**
 * @program: InfiniteChat
 * @class: registerConstant
 * @description: 常量类：注册功能用到的一些常量
 * @author: zhaoaq
 * @create: 2025-09-11 15:42
 **/
public class registerConstant {
    // 在缓存场景中，可能用它作为 Redis 存储验证码的键名前缀
    // （例如 register:code:13800138000 表示手机号 13800138000 的注册验证码）
    public static final String REGISTER_CODE = "register:code:";
}
