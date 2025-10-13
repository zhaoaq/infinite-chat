package com.zhaoaq.infinitechat.offlinedatastoreservice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zhaoaq.infinitechat.offlinedatastoreservice.model.Message;


public interface MessageService extends IService<Message> {

    OfflineMessageResponse getOfflineMessage(OfflineMessageRequest request);

    //  存储离线消息
    void saveOfflineMessage(String message);
}
