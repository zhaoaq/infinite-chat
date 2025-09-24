package com.zhaoaq.infinitechat.realtimecommunicationservice.constants;

import lombok.Getter;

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
