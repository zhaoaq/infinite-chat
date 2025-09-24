package com.zhaoaq.infinitechat.authenticationservice.data.common.sms;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: SMSRequest
 * @description: 短信服务请求体
 * @author: zhaoaq
 * @create: 2025-09-15 11:18
 **/
@Data
@Accessors(chain = true)
public class SMSRequest {
    private String phone;
}
