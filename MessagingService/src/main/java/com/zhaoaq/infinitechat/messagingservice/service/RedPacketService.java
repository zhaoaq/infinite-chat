package com.zhaoaq.infinitechat.messagingservice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zhaoaq.infinitechat.messagingservice.data.sendRedPacket.SendRedPacketRequest;
import com.zhaoaq.infinitechat.messagingservice.data.sendRedPacket.SendRedPacketResponse;
import com.zhaoaq.infinitechat.messagingservice.model.RedPacket;

public interface RedPacketService extends IService<RedPacket> {
    /**
     * 发送红包
     * @param request
     * @return
     * @throws Exception
     */
    SendRedPacketResponse sendRedPacket(SendRedPacketRequest request) throws Exception;

    /**
     * 红包过期处理
     *
     * @param redPacketId 红包Id
     */
    void handleExpiredRedPacket(Long redPacketId);
}
