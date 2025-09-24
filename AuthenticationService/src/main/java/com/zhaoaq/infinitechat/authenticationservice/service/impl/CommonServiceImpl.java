package com.zhaoaq.infinitechat.authenticationservice.service.impl;

import com.zhaoaq.infinitechat.authenticationservice.constants.common.config.OSSConstant;
import com.zhaoaq.infinitechat.authenticationservice.constants.common.user.registerConstant;
import com.zhaoaq.infinitechat.authenticationservice.data.common.sms.SMSRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.common.sms.SMSResponse;
import com.zhaoaq.infinitechat.authenticationservice.data.common.uploadUrl.UploadUrlRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.common.uploadUrl.UploadUrlResponse;
import com.zhaoaq.infinitechat.authenticationservice.data.user.updateAvatarRequest.UpdateAvatarRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.user.updateAvatarRequest.UpdateAvatarResponse;
import com.zhaoaq.infinitechat.authenticationservice.service.CommonService;
import com.zhaoaq.infinitechat.authenticationservice.utils.OSSUtil;
import com.zhaoaq.infinitechat.authenticationservice.utils.RamdomNumUtil;
import com.zhaoaq.infinitechat.authenticationservice.utils.SendMailUtil;
import lombok.experimental.Accessors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
 * @program: InfiniteChat
 * @class: CommonServiceImpl
 * @description: 通用服务实现类
 * @author: zhaoaq
 * @create: 2025-09-15 11:35
 **/
@Slf4j
@Service
@Accessors(chain = true)
public class CommonServiceImpl implements CommonService {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Autowired
    private OSSUtil ossUtil;

    @Override
    public SMSResponse sendSms(SMSRequest Request) {
        String phone = Request.getPhone();

        // 定义一个工具类专门产生手机验证码
        String code = RamdomNumUtil.getRandomNum();

        // 将code和phone绑定，需要Redis
        stringRedisTemplate.opsForValue().set(registerConstant.REGISTER_CODE + phone, code, 5, TimeUnit.SECONDS);
        // set ex key v 10

        //new SMSUtil().sendServiceSms(phone, code);


        return new SMSResponse().setPhone(phone);
    }

    // service
    @Override
    public void sendMail(String targetMail) {
        String code = new RamdomNumUtil().getRandomNum();
        new SendMailUtil().sendEmailCode(targetMail, code);
    }

    // 获取上传图像的URL
    @Override
    public UploadUrlResponse getUploadUrl(UploadUrlRequest request) throws Exception {
        String fileName = request.getFileName();
        String uploadUrl = ossUtil.uploadUrl(OSSConstant.BUCKET_NAME, fileName, OSSConstant.PICTURE_EXPIRE_TIME);
        String downloadUrl = ossUtil.download(OSSConstant.BUCKET_NAME, fileName);
        UploadUrlResponse response = new UploadUrlResponse();
        response.setUploadUrl(uploadUrl)
                .setDownloadUrl(downloadUrl);

        return response;
    }

    // 用户更改头像
    @Override
    public UpdateAvatarResponse updateAvatar(UpdateAvatarRequest request) {
        return null;
    }
}
