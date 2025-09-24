package com.zhaoaq.infinitechat.authenticationservice.controller;

import com.zhaoaq.infinitechat.authenticationservice.common.Result;
import com.zhaoaq.infinitechat.authenticationservice.data.user.login.LoginRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.user.login.LoginResponse;
import com.zhaoaq.infinitechat.authenticationservice.data.user.loginCode.LoginCodeRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.user.loginCode.LoginCodeResponse;
import com.zhaoaq.infinitechat.authenticationservice.data.user.register.RegisterRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.user.register.RegisterResponse;
import com.zhaoaq.infinitechat.authenticationservice.data.user.updateAvatarRequest.UpdateAvatarRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.user.updateAvatarRequest.UpdateAvatarResponse;
import com.zhaoaq.infinitechat.authenticationservice.service.UserService;
import com.zhaoaq.infinitechat.authenticationservice.utils.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

/**
 * @program: InfiniteChat
 * @class: UserController
 * @description: 用户类路由
 * @author: zhaoaq
 * @create: 2025-09-09 21:15
 **/

@Slf4j // 添加日志
@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    @Autowired
    @Resource
    private UserService userService;

    // 测试接口 /api/v1/user/hello
    @GetMapping("/hello")
    public String hello(){
        return "hello world";
    }

    // 测试接口 /api/v1/user/ping
    @PostMapping("/ping")
    public String ping(){
        return "ping pong";
    }

    // 注册接口 /api/v1/user/register
    @PostMapping("/register")
    public Result<RegisterResponse> register(@Valid @RequestBody RegisterRequest request){
        RegisterResponse response = userService.register(request);
        return Result.OK(response);
    }

    // 用户密码登陆接口 /api/v1/user/login
    @PostMapping("/login")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request){
        LoginResponse response = userService.login(request);
        return Result.OK(response);
    }

    // // 用户验证码登陆接口 /api/v1/user/loginCode
    @PostMapping("/loginCode")
    public Result<LoginCodeResponse> loginCode(@Valid @RequestBody LoginCodeRequest request){
        LoginCodeResponse response = userService.loginCode(request);
        return Result.OK(response);
    }

    // 更新头像接口
    @PatchMapping("/avatar")
    public Result<UpdateAvatarResponse> updateAvatar(@Valid @RequestBody UpdateAvatarRequest request,
                                                     @RequestHeader String Authorization) throws Exception {
        String id = JwtUtil.parse(Authorization).getSubject(); // Authorization是生成的jwt，为了获取用户id
        UpdateAvatarResponse response = userService.updateAvatar(id, request);
        return Result.OK(response);
    }
}
