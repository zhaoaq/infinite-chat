package com.zhaoaq.infinitechat.messagingservice.controller;

import com.zhaoaq.infinitechat.messagingservice.common.Result;
import com.zhaoaq.infinitechat.messagingservice.data.sendMsg.SendMsgRequest;
import com.zhaoaq.infinitechat.messagingservice.data.sendMsg.SendMsgResponse;
import com.zhaoaq.infinitechat.messagingservice.feign.ContactServiceFeign;
import com.zhaoaq.infinitechat.messagingservice.service.MessageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @program: InfiniteChat
 * @class: SendMsgController
 * @description: 主要作用就是转发消息
 * @author: zhaoaq
 * @create: 2025-09-28 23:47
 **/
@Slf4j
@RestController
@RequestMapping("/api/v1/test")
public class SendMsgController {
    @Autowired
    private ContactServiceFeign contactServiceFeign;

    @Autowired
    private MessageService messageService;

    // http://127.0.0.1:8080/api/v1/test/feign
    @GetMapping("/feign")
    public Result<?> getUser(){
        log.info("开始调用 ContactService 获取用户信息");
        Result<?> user = contactServiceFeign.getUser();// 可以把隔壁的用户信息返回给当前微服务
        log.info("获取用户信息成功: {}", user);
        return Result.OK(user);
    }

    @PostMapping("/v1/chat/session")
    public Result<SendMsgResponse> sendMsg(@RequestBody SendMsgRequest request) throws Exception{
        SendMsgResponse response = messageService.sendMessage(request);
        log.info("开始创建会话");
        return Result.OK(response);
    }


}
