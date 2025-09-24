package com.zhaoaq.infinitechat.authenticationservice.config;

import cn.hutool.jwt.JWTHeader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * @program: InfiniteChat
 * @class: Interceptors
 * @description: 自定义拦截器类
 * @author: zhaoaq
 * @create: 2025-09-21 22:51
 **/
@Configuration
public class Interceptors implements WebMvcConfigurer {

    @Autowired
    private SourceHandler sourceHandler;

    @Autowired
    private JwtHandler jwtHandler;

    @Override
    public void addInterceptors(InterceptorRegistry registry){
        // 注册自定义拦截器对象
        registry.addInterceptor(sourceHandler)
                .addPathPatterns("/**"); // 设置拦截器拦截的请求路径。所有进入应用的请求都会被 SourceHandler 处理

        // 只拦截 /api/v1/user/avatar 路径的请求
        // 用于对该特定路径进行JWT认证检查
        registry.addInterceptor(jwtHandler)
                .addPathPatterns(new ArrayList<String>(Arrays.asList("/api/v1/user/avatar")));
    }
}
