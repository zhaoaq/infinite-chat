package com.zhaoaq.infinitechat.authenticationservice.exception;

import com.zhaoaq.infinitechat.authenticationservice.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;

/**
 * @program: InfiniteChat
 * @class: GlobalExceptionHandler
 * @description: 自定义捕获并处理全局异常。GlobalExceptionHandler 中异常处理的目的
 * 统一异常响应格式：将所有异常封装成统一的 Result<?> 响应体格式，避免直接向客户端暴露原始异常信息
 * 集中处理异常：避免在每个 Controller 方法中重复编写 try-catch 逻辑，提供全局的异常捕获和处理机制
 * 日志记录：统一记录异常日志，便于问题追踪和调试
 * @author: zhaoaq
 * @create: 2025-09-11 15:58
 **/
@Slf4j
// @ControllerAdvice
// @ResponseBody // 希望把这种错误信息放到请求体里面
@RestControllerAdvice // 前两个注解的缩写
public class GlobalExceptionHandler {
    @ExceptionHandler(value = Throwable.class) // 指明捕获的是哪种异常。Throwable.class通常用于统一异常处理，避免在每个 Controller 方法中重复编写 try-catch 逻辑。
    public Result<?> handleException(Throwable err){
        log.error("未知错误：{}", err.getMessage());
        return Result.ServerError(err.getMessage());
    }

    @ExceptionHandler(value = UserException.class) // 指明捕获的是UserException用户异常
    public Result<?> handleUserException(UserException err){
        log.error("用户错误信息：{}", err.getMessage());
        return Result.UserError(err.getCode(), err.getMessage());
    }

    @ExceptionHandler(value = CodeException.class) // 指明捕获的是CodeException用户异常
    public Result<?> handleCodeException(CodeException err){
        log.error("验证码信息错误：{}", err.getMessage());
        return Result.UserError(err.getCode(), err.getMessage());
    }

    @ExceptionHandler(value = DatabaseException.class) // 指明捕获的是DatabaseException用户异常
    public Result<?> handleDatabaseException(DatabaseException  err){
        log.error("数据库错误：{}", err.getMessage());
        return Result.DatabaseError(err.getMessage()); // 不用用枚举类给code了，因为这是服务器内部错误
    }

    @ExceptionHandler(value = MethodArgumentNotValidException.class) // MethodArgumentNotValidException
    public Result<?> handleValidException(MethodArgumentNotValidException e){
        // 获取数据绑定结果，包含所有校验失败的字段信息
        BindingResult bindingResult = e.getBindingResult();
        HashMap<String, String> errorMap = new HashMap<>();

        //将每个出错字段的名称和错误信息存入
        bindingResult.getFieldErrors().forEach(fieldError -> {
            errorMap.put(fieldError.getField(), fieldError.getDefaultMessage());
        });

        log.error("数据校验出现问题，错误信息为：{}", e.getMessage(), errorMap);
        return Result.ValidError(errorMap.toString()); // 不用用枚举类给code了，因为这是服务器内部错误
    }


}
