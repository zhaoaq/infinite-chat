package com.zhaoaq.infinitechat.authenticationservice.constants.common.user;

import lombok.Data;

/**
 * @program: InfiniteChat
 * @class: ErrorEnum
 * @description: 枚举定义一些自定义的错误。枚举类的特征是不可修改，因此和@Data冲突，因为给了set方法就给了更改的入口。
 * @author: zhaoaq
 * @create: 2025-09-11 16:28
 **/

public enum ErrorEnum {
    // 400 01 02 03
    // 500 01 02 03

    ERROR(400, "错误"),

    REGISTER_ERROR(40001, "注册失败，用户已存在"),

    CODE_ERROR(40002, "验证码错误"),

    LOGIN_ERROR(40003, "登录失败，用户或密码错误"),

    NO_USER_ERROR(40004, "用户不存在"),

    SYSTEM_ERROR(50000, "系统内部异常"),

    UPDATE_AVATAR_ERROR(50001, "更新头像失败")

    ;

    private final int code;

    private final String message;

    ErrorEnum(int code, String message)
    {
        this.code = code;
        this.message = message;
    }
    public int getCode()
    {
        return code;
    }

    public String getMessage()
    {
        return message;
    }


}
