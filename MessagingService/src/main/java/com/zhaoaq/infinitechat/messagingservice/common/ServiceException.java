package com.zhaoaq.infinitechat.messagingservice.common;

/**
 * @program: InfiniteChat
 * @class: ServiceException
 * @description:
 * @author: zhaoaq
 * @create: 2025-09-29 11:32
 **/
public class ServiceException extends RuntimeException{
    public ServiceException() {}
    public ServiceException(String message) { super(message);}
    public ServiceException(String message, Throwable cause) { super(message, cause);}
}
