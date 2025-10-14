package com.zhaoaq.infinitechat.offlinedatastoreservice.controller;

import com.zhaoaq.infinitechat.offlinedatastoreservice.common.Result;
import com.zhaoaq.infinitechat.offlinedatastoreservice.data.offlineMessage.OfflineMessageRequest;
import com.zhaoaq.infinitechat.offlinedatastoreservice.data.offlineMessage.OfflineMessageResponse;
import com.zhaoaq.infinitechat.offlinedatastoreservice.service.MessageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * @program: infinite-chat
 * @class: MessageController
 * @description:
 * @author: zhaoaq
 * @create: 2025-10-13 23:31
 **/
@RestController
@Slf4j
@RequestMapping("/api/v1/offline")
public class MessageController {
    @Autowired
    private MessageService messageService;

    @GetMapping("/message")
    public Result<OfflineMessageResponse> getOfflineMessage(@Valid OfflineMessageRequest request){
        OfflineMessageResponse offlineMessageResponse = messageService.getOfflineMessage(request);
        return Result.ok(offlineMessageResponse);
    }
}
