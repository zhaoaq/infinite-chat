package com.zhaoaq.infinitechat.authenticationservice.data.common.sms;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: SMSResponse
 * @description: SMS短信响应体
 * @author: zhaoaq
 * @create: 2025-09-15 11:20
 **/
@Data
@Accessors(chain = true)
public class SMSResponse {
    private String phone;
}
