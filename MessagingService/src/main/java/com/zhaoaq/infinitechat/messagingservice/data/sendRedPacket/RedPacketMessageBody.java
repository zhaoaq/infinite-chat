package com.zhaoaq.infinitechat.messagingservice.data.sendRedPacket;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: RedPacketMessageBody
 * @description: 封装红包消息的内容结构
 * @author: zhaoaq
 * @create: 2025-10-02 22:39
 **/
@Data
@Accessors(chain = true)
public class RedPacketMessageBody {

    private String content;

    private String redPacketWrapperText;
}
