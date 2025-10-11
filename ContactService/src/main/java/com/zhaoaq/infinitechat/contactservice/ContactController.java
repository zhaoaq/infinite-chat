package com.zhaoaq.infinitechat.contactservice;

import com.zhaoaq.infinitechat.contactservice.common.Result;
import com.zhaoaq.infinitechat.contactservice.data.user.UserRequest;
import com.zhaoaq.infinitechat.contactservice.data.user.UserResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * @program: InfiniteChat
 * @class: ContactController
 * @description:
 * @author: zhaoaq
 * @create: 2025-09-28 23:27
 **/
@RestController
@RequestMapping("/api/v1/contact")
public class ContactController {
    // http://127.0.0.1:8084/api/v1/contact/user
    @GetMapping("/user")
    public Result<UserResponse> getUser(){
        UserResponse userResponse = new UserResponse();
        userResponse.setAvatar("www.baidu.com");
        return Result.OK(userResponse);
    }
}
