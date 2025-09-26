package com.zhaoaq.infinitechat.realtimecommunicationservice.service;

import com.zhaoaq.infinitechat.realtimecommunicationservice.data.receivemessage.ReceiveMessageRequest;
import com.zhaoaq.infinitechat.realtimecommunicationservice.data.receivemessage.ReceiveMessageResponse;

public interface RcvMsgService {
    ReceiveMessageResponse receiveMessage(ReceiveMessageRequest request);
}
