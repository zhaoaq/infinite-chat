package com.zhaoaq.infinitechat.authenticationservice.utils;

import java.util.Random;

/**
 * @program: InfiniteChat
 * @class: RamdomNumUtil
 * @description: 产生手机验证码
 * @author: zhaoaq
 * @create: 2025-09-15 11:40
 **/
public class RamdomNumUtil {
    public static String getRandomNum(){
        Random random = new Random();

        int num = random.nextInt(900000) + 100000;

        return String.format("%06d", num);
    }
}
