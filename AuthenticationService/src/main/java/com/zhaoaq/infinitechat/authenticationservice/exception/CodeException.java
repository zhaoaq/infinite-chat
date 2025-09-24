package com.zhaoaq.infinitechat.authenticationservice.exception;

import com.zhaoaq.infinitechat.authenticationservice.constants.common.user.ErrorEnum;

public class CodeException extends RuntimeException {
  private final int code;

  // 构造函数
  public CodeException(String message) {
    super(message); // super调用父类的构造方法。还可以调用父类的普通方法。

    this.code = ErrorEnum.CODE_ERROR.getCode();
  }

  // 用枚举里面的异常信息的构造函数
  public CodeException(ErrorEnum errorEnum) {
    super(errorEnum.getMessage());

    this.code = errorEnum.getCode();
  }

  // 用这里直接创建的错误信息的构造函数
  public CodeException(ErrorEnum errorEnum, String message) {
    super(message);

    this.code = errorEnum.getCode();
  }


  public int getCode() {
    return code;
  }


}
