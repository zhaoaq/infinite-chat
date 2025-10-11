package com.zhaoaq.infinitechat.messagingservice.data.sendRedPacket;

import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * @program: InfiniteChat
 * @class: SendRedPacketRequest
 * @description: 发送红包请求体
 * @author: zhaoaq
 * @create: 2025-10-02 13:39
 **/

//{
//        "sessionId": 123456789,
//        "receiveUserId": 987654321,
//        "sendUserId": 456789123,
//        "type": 3,                    // 消息类型
//        "sessionType": 1,
//        "body": {
//        "redPacketType": 1,
//        "totalAmount": 100.00,
//        "totalCount": 10,
//        "redPacketWrapperText": "恭喜发财，大吉大利"
//        }
//        }

@Data
@Accessors(chain = true)
public class SendRedPacketRequest {
    private Long sessionId;

    private Long receiveUserId;

    private Long sendUserId;

    private Integer type;

    private Integer sessionType;

    private Body body;

    @Data
    @Accessors(chain = true)
    public static class Body {

        private Integer redPacketType;

        private BigDecimal totalAmount;

        private Integer totalCount;

        private String redPacketWrapperText;
    }
}
