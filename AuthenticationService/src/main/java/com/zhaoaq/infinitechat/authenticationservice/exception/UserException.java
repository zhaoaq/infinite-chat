package com.zhaoaq.infinitechat.authenticationservice.exception;

import com.zhaoaq.infinitechat.authenticationservice.constants.common.user.ErrorEnum;
/**
 * @program: InfiniteChat
 * @class: UserException
 * @description: 用户相关的异常。UserException 继承 RuntimeException 后，它就具备了以下特性：
 * 无需强制处理：在调用可能抛出 UserException 的方法时，编译器不会报错，程序员可以选择是否捕获它（灵活度更高）。
 * 表示业务逻辑异常：通常用于封装项目中的自定义业务异常（比如 “用户不存在”“手机号已注册” 等），
 * 与系统级异常（如 NullPointerException）区分开。
 * @author: zhaoaq
 * @create: 2025-09-11 16:21
 **/

public class UserException extends RuntimeException{

    private final int code;

    public UserException(String message) {
        super(message); // super调用父类的构造方法。还可以调用父类的普通方法。

        this.code = ErrorEnum.REGISTER_ERROR.getCode();
    }

    // 用枚举里面的异常信息
    public UserException(ErrorEnum errorEnum) {
        super(errorEnum.getMessage());

        this.code = errorEnum.getCode();
    }

    // 用这里直接创建的错误信息
    public UserException(ErrorEnum errorEnum, String message) {
        super(message);

        this.code = errorEnum.getCode();
    }


    public int getCode() {
        return code;
    }
}
