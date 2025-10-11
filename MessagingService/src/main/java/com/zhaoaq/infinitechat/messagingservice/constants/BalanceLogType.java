package com.zhaoaq.infinitechat.messagingservice.constants;

/**
 * @program: InfiniteChat
 * @class: BalanceLogType
 * @description: 余额日志类型枚举。
 * @author: zhaoaq
 * @create: 2025-10-02 14:35
 **/
public enum BalanceLogType {
    SEND_RED_PACKET(1, "发送红包"),
    RECEIVE_RED_PACKET(2, "领取红包"),
    REFUND_RED_PACKET(3, "红包退回");

    private final int type;
    private final String description;

    BalanceLogType(int type, String description) {
        this.type = type;
        this.description = description;
    }

    public int getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }
}
