package com.zhaoaq.infinitechat.messagingservice.data.getRedPacket;

import com.zhaoaq.infinitechat.messagingservice.data.receiveRedPacket.RedPacketUser;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.List;

/**
 * @program: InfiniteChat
 * @class: RedPacketResponse
 * @description: 其他响应类如 SendRedPacketResponse、ReceiveRedPacketResponse 主要用于操作结果反馈
 * RedPacketResponse 专注于数据展示，用于红包详情页面
 * @author: zhaoaq
 * @create: 2025-10-03 01:14
 **/
@Data
@AllArgsConstructor
@Accessors(chain = true)
public class RedPacketResponse {

    private List<RedPacketUser> list;

    private String senderName;

    private String senderAvatar;

    /**
     * 红包封面文案
     */
    private String redPacketWrapperText;

    /**
     * 红包类型：1普通红包，2拼手气红包
     */
    private Integer redPacketType;

    /**
     * 红包总金额
     */
    private BigDecimal totalAmount;

    /**
     * 红包总个数
     */
    private Integer totalCount;

    /**
     * 剩余金额
     */
    private BigDecimal remainingAmount;

    /**
     * 剩余个数
     */
    private Integer remainingCount;

    /**
     * 状态：0正常,1未领取完，2已领取完，3已过期
     */
    private Integer status;

    public RedPacketResponse(Integer status) {
        this.status = status;
    }
}
