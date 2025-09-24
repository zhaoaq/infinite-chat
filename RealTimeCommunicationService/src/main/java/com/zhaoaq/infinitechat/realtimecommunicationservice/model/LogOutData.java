package com.zhaoaq.infinitechat.realtimecommunicationservice.model;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: LogOutData
 * @description: 退出登录相关数据
 * @author: zhaoaq
 * @create: 2025-09-24 02:50
 **/
@Data
@Accessors(chain = true)
public class LogOutData {

    private Integer userUuid;
}
