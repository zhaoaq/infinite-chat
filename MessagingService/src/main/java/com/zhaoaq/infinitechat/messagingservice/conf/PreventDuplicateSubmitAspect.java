package com.zhaoaq.infinitechat.messagingservice.conf;

import com.zhaoaq.infinitechat.messagingservice.utils.PreventDuplicateSubmit;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.rmi.ServerException;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @program: InfiniteChat
 * @class: PreventDuplicateSubmitAspect
 * @description: 防止重复提交AOP
 * @author: zhaoaq
 * @create: 2025-10-04 03:11
 **/
@Component
@Slf4j
@Aspect
public class PreventDuplicateSubmitAspect {
    private final Map<String, Long> requestCache = new ConcurrentHashMap<>(); // 记录、判断是不是重复提交

    // AOP切点对象：这是Spring AOP框架自动注入的核心对象
    // 作用：
    // 提供对被拦截方法的访问，拦截所有带有 @PreventDuplicateSubmit 注解的方法
    // 可以获取方法签名、参数、目标对象等信息
    public Object preventDuplicate(ProceedingJoinPoint joinPoint, PreventDuplicateSubmit preventDuplicateSubmit) throws ServerException {
        // 根据方法名和参数给每次请求生成唯一键
        String key = joinPoint.getSignature().toShortString() + Arrays.toString(joinPoint.getArgs());

        long currentTime = System.currentTimeMillis();
        Long lastRequestTime = requestCache.get(key);

        if(lastRequestTime != null && (currentTime - lastRequestTime) < preventDuplicateSubmit.timeout()){
            log.warn("Duplicate submission detected for method: {}", key);
            throw new ServerException("请勿重复提交请求");
        }

        // 更新时间
        requestCache.put(key, currentTime);

        try {
            return joinPoint.proceed(); // 执行这个切面
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}
