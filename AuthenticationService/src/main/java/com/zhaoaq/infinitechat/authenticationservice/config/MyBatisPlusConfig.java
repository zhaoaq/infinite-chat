package com.zhaoaq.infinitechat.authenticationservice.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @program: InfiniteChat
 * @class: MyBatisPlusConfig
 * @description: MyBatisPlus配置类
 * @author: zhaoaq
 * @create: 2025-09-10 16:34
 **/
@Configuration
@MapperScan("com.zhaoaq.infinitechat.authenticationservice.mapper") // 告诉springboot mapper在哪里
public class MyBatisPlusConfig {

    /**
     * 拦截器配置
     * @return
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        // 分页插件
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        return interceptor;
    }
}
