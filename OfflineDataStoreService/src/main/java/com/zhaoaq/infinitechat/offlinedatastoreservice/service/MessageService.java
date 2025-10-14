package com.zhaoaq.infinitechat.offlinedatastoreservice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zhaoaq.infinitechat.offlinedatastoreservice.data.offlineMessage.OfflineMessageRequest;
import com.zhaoaq.infinitechat.offlinedatastoreservice.data.offlineMessage.OfflineMessageResponse;
import com.zhaoaq.infinitechat.offlinedatastoreservice.model.Message;


public interface MessageService extends IService<Message> {

    // 获取离线消息
    OfflineMessageResponse getOfflineMessage(OfflineMessageRequest request);

    //  存储离线消息
    void saveOfflineMessage(String message);
}
