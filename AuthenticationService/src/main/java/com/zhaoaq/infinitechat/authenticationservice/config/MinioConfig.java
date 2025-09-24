package com.zhaoaq.infinitechat.authenticationservice.config;

import io.minio.MinioClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @program: InfiniteChat
 * @class: MinioConfig
 * @description: Minio配置类
 * @author: zhaoaq
 * @create: 2025-09-15 17:45
 **/
@Configuration
public class MinioConfig {
    // springboot没有monio的starter包，所以需要自己添加
    @Value("${minio.url}") // 拿到配置文件里的值
    private String url;

    @Value("${minio.access-key}")
    private String accessKey;

    @Value("${minio.secret-key}")
    private String secretKey;

    @Bean
    public MinioClient minioClient() {
        return MinioClient.builder()
                .endpoint(url)
                .credentials(accessKey, secretKey)
                .build();
    }
}
