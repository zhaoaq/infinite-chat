package com.zhaoaq.infinitechat.realtimecommunicationservice.constants;

import lombok.Getter;

@Getter
public enum MessageTpyeEnum {
    ACK(1),

    LOG_OUT(2),

    HEART_BEAT(5),

    ILLEAGAL(99);

    private final Integer code;

    MessageTpyeEnum(Integer code) {
        this.code = code;
    }

    public static MessageTpyeEnum of(Integer type){

        switch (type){
            case 1:
                return ACK;
            case 2:
                return LOG_OUT;
            case 5:
                return HEART_BEAT;
            default:
                return ILLEAGAL;
        }
    }
}
