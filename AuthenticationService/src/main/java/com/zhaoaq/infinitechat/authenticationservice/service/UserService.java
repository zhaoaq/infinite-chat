package com.zhaoaq.infinitechat.authenticationservice.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zhaoaq.infinitechat.authenticationservice.data.user.login.LoginRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.user.login.LoginResponse;
import com.zhaoaq.infinitechat.authenticationservice.data.user.loginCode.LoginCodeRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.user.loginCode.LoginCodeResponse;
import com.zhaoaq.infinitechat.authenticationservice.data.user.register.RegisterRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.user.register.RegisterResponse;
import com.zhaoaq.infinitechat.authenticationservice.data.user.updateAvatarRequest.UpdateAvatarRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.user.updateAvatarRequest.UpdateAvatarResponse;
import com.zhaoaq.infinitechat.authenticationservice.model.User;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.stereotype.Service;

import javax.jws.soap.SOAPBinding;
import javax.validation.Valid;

/**
* @author zhaoaq
* @description 针对表【user(用户表)】的数据库操作Service
* @createDate 2025-09-10 16:18:53
*/
public interface UserService extends IService<User> {

    default User getOnly(QueryWrapper<User> wrapper, boolean throwEx){
        wrapper.last("limit 1");
        return this.getOne(wrapper, throwEx);
    }

    RegisterResponse register(RegisterRequest registerRequest);

    LoginResponse login(LoginRequest request);

    LoginCodeResponse loginCode(LoginCodeRequest request);

    UpdateAvatarResponse updateAvatar(String id, @Valid UpdateAvatarRequest request);
}
