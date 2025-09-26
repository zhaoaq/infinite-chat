package com.zhaoaq.infinitechat.authenticationservice.common;

import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.http.HttpStatus;

/**
 * @program: InfiniteChat
 * @class: Result
 * @description: 接口响应体的约定
 * @author: zhaoaq
 * @create: 2025-09-10 17:41
 **/
@Data
@Accessors(chain = true)
public class Result<T> {
    private int code;

    private String message;

    private T data;

    // 错误：静态方法不能直接使用类的泛型 T
    // public static Result<T> ok(T data) { ... } // 编译报错：无法识别 T
    // 正确：声明方法级泛型 <T>
    // public static <T> Result<T> ok(T data) { ... }

    // 正常回应
    public static <T> Result<T> OK(T data){
        Result<T> r = new Result<>();
        return r.setCode(HttpStatus.OK.value()).setData(data);

    }

    // 数据库错误
    public static <T> Result<T> DatabaseError(String message){
        Result<T> r = new Result<>();
        return r.setCode(HttpStatus.INTERNAL_SERVER_ERROR.value()).setMessage(message);
    }

    // 服务器错误
    public static <T> Result<T> ServerError(String message){
        Result<T> r = new Result<>();
        return r.setCode(HttpStatus.INTERNAL_SERVER_ERROR.value()).setMessage(message);
    }

    // 用户异常
    public static <T> Result<T> UserError(int code, String message){
        Result<T> r = new Result<>();
        return r.setCode(code).setMessage(message); // 用code是因为这个状态吗是我们自定义的
    }

    // 校验异常
    public static <T> Result<T> ValidError(String message){
        Result<T> r = new Result<>();
        return r.setCode(HttpStatus.BAD_REQUEST.value()).setMessage(message);
    }
}
