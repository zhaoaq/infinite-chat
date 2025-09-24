package com.zhaoaq.infinitechat.realtimecommunicationservice.model;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: HeartBody
 * @description: 心跳相关数据
 * @author: zhaoaq
 * @create: 2025-09-24 02:44
 **/
@Data
@Accessors(chain = true)
public class HeartBody {

    private Integer type;
    // 不同类型的心跳可能表示不同的状态或用途：
    //    普通心跳：仅表示连接活跃
    //    状态心跳：携带用户状态信息（在线、忙碌、离开等）
    //    健康检查心跳：检查服务可用性

    private String message;
}
