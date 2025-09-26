package com.zhaoaq.infinitechat.realtimecommunicationservice.common;

import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.http.HttpStatus;

/**
 * @program: InfiniteChat
 * @class: Result
 * @description: 统一的响应体
 * @author: zhaoaq
 * @create: 2025-09-24 21:27
 **/
@Data
@Accessors(chain = true)
public class Result<T> {
    private int code;

    private String msg;

    private T data;

    public static <T> Result<T> OK(T data){
        Result<T> r = new Result<>();

        return r.setCode(HttpStatus.OK.value()).setData(data);
    }

    // 校验异常
    public static <T> Result<T> ValidError(String msg){
        Result<T> r = new Result<T>();

        return r.setCode(HttpStatus.BAD_REQUEST.value()).setMsg(msg);
    }

    public static <T> Result<T> DatabaseError(String msg){
        Result<T> r = new Result<>();

        return r.setCode(HttpStatus.INTERNAL_SERVER_ERROR.value()).setMsg(msg);
    }

    public static <T> Result<T> ServerError(String msg){
        Result<T> r = new Result<>();

        return r.setCode(HttpStatus.INTERNAL_SERVER_ERROR.value()).setMsg(msg);
    }

    public static <T> Result<T> UserError(int code, String msg){
        Result<T> r = new Result<>();

        return r.setCode(code).setMsg(msg);
    }
}
