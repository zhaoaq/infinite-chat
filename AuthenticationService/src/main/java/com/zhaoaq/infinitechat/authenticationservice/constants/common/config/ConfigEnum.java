package com.zhaoaq.infinitechat.authenticationservice.constants.common.config;

import lombok.Getter;

/**
 * @program: InfiniteChat
 * @class: ConfigEnum
 * @description: 短信服务常量配置
 * @author: zhaoaq
 * @create: 2025-09-15 12:42
 **/
@Getter
public enum ConfigEnum {
    SMS_ACCESS_KEY_ID("smsAccessKeyId", "LTAI5t9w4h8x2HkQuBnrxWV9"),
    SMS_ACCESS_KEY_SECRET("smsAccessKeySecret","NXKO23aTAdWhJMKosJPo0HTJXkR5yn"),
    SMS_SIG_NAME("smsSigName","zhaoaq_sms"),
    SMS_TEMPLATE_CODE("smsTemplateCode","SMS_471490089"),
    TOKEN_SECRET_KEY("tokenSecretKey","zhaoaq_jwt");


    private final String value;
    private final String text;

    ConfigEnum(String text, String value){
        this.text = text;
        this.value = value;
    }
}
