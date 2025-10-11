package com.zhaoaq.infinitechat.authenticationservice.utils;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.zhaoaq.infinitechat.authenticationservice.constants.common.config.ConfigEnum;
import com.zhaoaq.infinitechat.authenticationservice.constants.common.config.TimeOutEnum;
import io.jsonwebtoken.*;


import java.time.Duration;
import java.util.Date;

/**
 * @program: InfiniteChat
 * @class: JwtUtil
 * @description: jwt工具类
 * @author: zhaoaq
 * @create: 2025-09-15 15:39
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
                .setSigningKey(ConfigEnum.TOKEN_SECRET_KEY.getValue()) // 设置秘钥
                .parseClaimsJws(token)
                .getBody();

        return claims;
    }
}
