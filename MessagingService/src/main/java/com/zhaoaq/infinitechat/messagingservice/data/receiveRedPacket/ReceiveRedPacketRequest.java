package com.zhaoaq.infinitechat.messagingservice.data.receiveRedPacket;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: ReceiveRedPacketRequest
 * @description: 抢红包请求体
 * @author: zhaoaq
 * @create: 2025-10-03 00:09
 **/
@Data
@Accessors(chain = true)
public class ReceiveRedPacketRequest {

    private Long userId;

    private Long redPacketId;
}
