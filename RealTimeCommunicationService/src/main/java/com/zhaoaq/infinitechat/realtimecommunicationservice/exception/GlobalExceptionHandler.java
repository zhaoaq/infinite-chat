package com.zhaoaq.infinitechat.realtimecommunicationservice.exception;

import com.zhaoaq.infinitechat.realtimecommunicationservice.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;

/**
 * @program: InfiniteChat
 * @class: GlobalExceptionHandler
 * @description: 全局异常处理
 * @author: zhaoaq
 * @create: 2025-09-25 23:14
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
