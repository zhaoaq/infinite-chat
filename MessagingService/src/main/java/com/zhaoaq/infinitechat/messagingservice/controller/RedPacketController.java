package com.zhaoaq.infinitechat.messagingservice.controller;

import com.zhaoaq.infinitechat.messagingservice.common.Result;
import com.zhaoaq.infinitechat.messagingservice.data.getRedPacket.RedPacketResponse;
import com.zhaoaq.infinitechat.messagingservice.data.receiveRedPacket.ReceiveRedPacketRequest;
import com.zhaoaq.infinitechat.messagingservice.data.receiveRedPacket.ReceiveRedPacketResponse;
import com.zhaoaq.infinitechat.messagingservice.data.sendRedPacket.SendRedPacketRequest;
import com.zhaoaq.infinitechat.messagingservice.data.sendRedPacket.SendRedPacketResponse;
import com.zhaoaq.infinitechat.messagingservice.service.GetRedPacketService;
import com.zhaoaq.infinitechat.messagingservice.service.RedPacketReceiveService;
import com.zhaoaq.infinitechat.messagingservice.service.RedPacketService;
import com.zhaoaq.infinitechat.messagingservice.utils.PreventDuplicateSubmit;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @program: InfiniteChat
 * @class: RedPacketController
 * @description: 红包控制类
 * @author: zhaoaq
 * @create: 2025-10-02 11:41
 **/
@RestController
@RequestMapping("/api/v1/chat/redPacket")
public class RedPacketController {
    @Autowired
    private RedPacketService redPacketService;

    @Autowired
    private RedPacketReceiveService redPacketReceiveService;

    @Autowired
    private GetRedPacketService getRedPacketService;

    @SneakyThrows
    @PreventDuplicateSubmit // 防止重复提交
    @PostMapping("/send")
    public Result<SendRedPacketResponse> sendRedPacket(@RequestBody SendRedPacketRequest request) {
        SendRedPacketResponse response = redPacketService.sendRedPacket(request);

        return Result.OK(response);
    }

    @SneakyThrows
    @PostMapping("/receive")
    public Result<ReceiveRedPacketResponse> receiveRedPacket(@RequestBody ReceiveRedPacketRequest request) {
        ReceiveRedPacketResponse response = redPacketReceiveService.receiveRedPacket(request.getUserId(), request.getRedPacketId());

        return Result.OK(response);
    }

    // 查看红包被领取的详情
    @GetMapping("/{redPacketId}")
    public Result<RedPacketResponse> getRedPacket(@PathVariable Long redPacketId,
                                                  @RequestParam(defaultValue = "1") Integer pageNum,
                                                  @RequestParam(defaultValue = "10") Integer pageSize) {

        RedPacketResponse response = getRedPacketService.getRedPacketDetails(redPacketId, pageNum, pageSize);

        return Result.OK(response);
    }
}
