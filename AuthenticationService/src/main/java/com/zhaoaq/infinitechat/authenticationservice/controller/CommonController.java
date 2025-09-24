package com.zhaoaq.infinitechat.authenticationservice.controller;

import cn.hutool.jwt.JWTUtil;
import com.zhaoaq.infinitechat.authenticationservice.common.Result;
import com.zhaoaq.infinitechat.authenticationservice.data.common.sms.SMSRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.common.sms.SMSResponse;
import com.zhaoaq.infinitechat.authenticationservice.data.common.uploadUrl.UploadUrlRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.common.uploadUrl.UploadUrlResponse;
import com.zhaoaq.infinitechat.authenticationservice.data.user.updateAvatarRequest.UpdateAvatarRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.user.updateAvatarRequest.UpdateAvatarResponse;
import com.zhaoaq.infinitechat.authenticationservice.service.CommonService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * @program: InfiniteChat
 * @class: CommonController
 * @description: 通用的验证码功能
 * @author: zhaoaq
 * @create: 2025-09-15 11:11
 **/
@Slf4j
@RestController
@RequestMapping("api/v1/user/common")
public class CommonController {

    @Autowired
    private CommonService commonService;
    @GetMapping("/sms")
    public Result<SMSResponse> sendSms(@RequestBody SMSRequest Request) throws Exception {
        SMSResponse response = commonService.sendSms(Request);
        return Result.OK(response);
    }

    // QQ邮箱
    @GetMapping("/getCode")
    public Result<String> mail(@Valid @RequestParam("targetEmail") String targetEmail) throws  Exception{
        commonService.sendMail(targetEmail);
        return Result.OK("邮箱发送成功");
    }

    // minio上传图片、视频等
    @GetMapping("/uploadUrl")
    public Result<UploadUrlResponse> getUploadUrl(@Valid UploadUrlRequest request) throws Exception {
        UploadUrlResponse response = commonService.getUploadUrl(request);
        return Result.OK(response);
    }

}
