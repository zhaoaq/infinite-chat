package com.zhaoaq.infinitechat.realtimecommunicationservice.utils;

import com.alibaba.cloud.commons.lang.StringUtils;
import com.zhaoaq.infinitechat.realtimecommunicationservice.constants.ConfigEnum;
import com.zhaoaq.infinitechat.realtimecommunicationservice.constants.TimeOutEnum;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.time.Duration;
import java.util.Date;

/**
 * @program: InfiniteChat
 * @class: JwtUtil
 * @description: 和登录认证模块同一个jwt生成类
 * @author: zhaoaq
 * @create: 2025-09-24 01:50
 **/
public class JwtUtil {

    // 传入手机号生成令牌
    public static final Duration expiration = Duration.ofHours(TimeOutEnum.JWT_TIME_OUT.getTimeOut());
    public static String generate(String userID){
        Date expireDate = new Date(System.currentTimeMillis() + expiration.toMillis());
        return Jwts.builder()
                .setSubject(userID)
                .setIssuedAt(new Date())
                .setExpiration(expireDate)
                .signWith(SignatureAlgorithm.HS512, ConfigEnum.TOKEN_SECRET_KEY.getValue())
                .compact();
    }
    // 解析令牌
    public static Claims parse(String token) throws JwtException {
        if (StringUtils.isEmpty(token)){
            throw new JwtException("token 为空");
        }

        // 这个Claims对象包含了许多属性，比如签发时间、过期时间以及存放的数据等
        Claims claims = null;
        // 解析失败了会抛出异常，所以我们要捕捉一下。token过期、token非法都会导致解析失败
        claims = Jwts.parser()
                .setSigningKey(ConfigEnum.TOKEN_SECRET_KEY.getValue()) // 设置密钥
                .parseClaimsJws(token)
                .getBody();

        return claims;
    }
}
