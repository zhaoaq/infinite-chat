package com.zhaoaq.infinitechat.realtimecommunicationservice.exception;
// 服务异常：账号或密码错误，info级别
public class ServiceException extends RuntimeException {
    public ServiceException() {}

    public ServiceException(String message) {
      super(message);
    }

    public ServiceException(String message, Throwable cause) {
      super(message, cause);
    }
}
