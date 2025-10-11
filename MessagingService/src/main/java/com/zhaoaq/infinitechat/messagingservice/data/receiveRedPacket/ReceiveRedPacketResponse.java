package com.zhaoaq.infinitechat.messagingservice.data.receiveRedPacket;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * @program: InfiniteChat
 * @class: ReceiveRedPacketResponse
 * @description: 抢红包响应体
 * @author: zhaoaq
 * @create: 2025-10-03 00:07
 **/
@Data
@AllArgsConstructor
@Accessors(chain = true)
public class ReceiveRedPacketResponse {

    private BigDecimal receivedAmount;

    private Integer status;
}
