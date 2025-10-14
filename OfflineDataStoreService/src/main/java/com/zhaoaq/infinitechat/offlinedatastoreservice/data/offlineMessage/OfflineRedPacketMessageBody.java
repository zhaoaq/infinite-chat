package com.zhaoaq.infinitechat.offlinedatastoreservice.data.offlineMessage;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @program: infinite-chat
 * @class: OfflineRedPacketMessageBody
 * @description:红包消息继承普通消息，但是多了一个封面的字段
 * @author: zhaoaq
 * @create: 2025-10-14 00:09
 **/
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
public class OfflineRedPacketMessageBody extends OfflineMessageBody {
    private String redPacketWrapperText;
}

