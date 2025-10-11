package com.zhaoaq.infinitechat.realtimecommunicationservice.controller;

import com.zhaoaq.infinitechat.realtimecommunicationservice.common.Result;
import com.zhaoaq.infinitechat.realtimecommunicationservice.data.receivemessage.ReceiveMessageRequest;
import com.zhaoaq.infinitechat.realtimecommunicationservice.data.receivemessage.ReceiveMessageResponse;
import com.zhaoaq.infinitechat.realtimecommunicationservice.service.RcvMsgService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * @program: InfiniteChat
 * @class: RcvMsgController
 * @description: 接受消息
 * @author: zhaoaq
 * @create: 2025-09-24 21:24
 **/
@RestController
@RequestMapping("/api/v1/message")
@Slf4j
@RequiredArgsConstructor
public class RcvMsgController {
    @Autowired
    private RcvMsgService rcvMsgService;
    @PostMapping("/user")
    public Result<ReceiveMessageResponse> receiveMessage(@Valid @RequestBody ReceiveMessageRequest request){
        ReceiveMessageResponse response = rcvMsgService.receiveMessage(request);
        return Result.OK(response);

    }
}
