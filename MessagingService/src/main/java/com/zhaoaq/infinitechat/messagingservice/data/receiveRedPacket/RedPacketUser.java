package com.zhaoaq.infinitechat.messagingservice.data.receiveRedPacket;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * @program: InfiniteChat
 * @class: RedPacketUser
 * @description:
 * @author: zhaoaq
 * @create: 2025-10-03 01:13
 **/
@Data
@AllArgsConstructor
@Accessors(chain = true)
public class RedPacketUser {

    private String userName;

    private String avatar;

    private String receivedAt;

    private BigDecimal amount;
}
