package com.zhaoaq.infinitechat.authenticationservice.service;

import com.zhaoaq.infinitechat.authenticationservice.data.common.sms.SMSRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.common.sms.SMSResponse;
import com.zhaoaq.infinitechat.authenticationservice.data.common.uploadUrl.UploadUrlRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.common.uploadUrl.UploadUrlResponse;
import com.zhaoaq.infinitechat.authenticationservice.data.user.updateAvatarRequest.UpdateAvatarRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.user.updateAvatarRequest.UpdateAvatarResponse;

import javax.validation.Valid;

public interface CommonService {
    SMSResponse sendSms(SMSRequest Request) throws Exception;

    void sendMail(String targetMail) throws Exception;

    UploadUrlResponse getUploadUrl(UploadUrlRequest request) throws Exception;

    UpdateAvatarResponse updateAvatar(@Valid UpdateAvatarRequest request);
}
