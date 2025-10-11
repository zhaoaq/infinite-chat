package com.zhaoaq.infinitechat.authenticationservice.service.impl;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhaoaq.infinitechat.authenticationservice.constants.common.user.ErrorEnum;
import com.zhaoaq.infinitechat.authenticationservice.constants.common.user.registerConstant;
import com.zhaoaq.infinitechat.authenticationservice.data.user.login.LoginRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.user.login.LoginResponse;
import com.zhaoaq.infinitechat.authenticationservice.data.user.loginCode.LoginCodeRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.user.loginCode.LoginCodeResponse;
import com.zhaoaq.infinitechat.authenticationservice.data.user.register.RegisterRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.user.register.RegisterResponse;
import com.zhaoaq.infinitechat.authenticationservice.data.user.updateAvatarRequest.UpdateAvatarRequest;
import com.zhaoaq.infinitechat.authenticationservice.data.user.updateAvatarRequest.UpdateAvatarResponse;
import com.zhaoaq.infinitechat.authenticationservice.exception.CodeException;
import com.zhaoaq.infinitechat.authenticationservice.exception.DatabaseException;
import com.zhaoaq.infinitechat.authenticationservice.exception.UserException;
import com.zhaoaq.infinitechat.authenticationservice.mapper.UserBalanceMapper;
import com.zhaoaq.infinitechat.authenticationservice.model.User;
import com.zhaoaq.infinitechat.authenticationservice.model.UserBalance;
import com.zhaoaq.infinitechat.authenticationservice.service.UserService;
import com.zhaoaq.infinitechat.authenticationservice.mapper.UserMapper;
import com.zhaoaq.infinitechat.authenticationservice.utils.JwtUtil;
import com.zhaoaq.infinitechat.authenticationservice.utils.NickNameGenratorUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
* @author zhaoaq
* @description 针对表【user(用户表)】的数据库操作Service实现
* @createDate 2025-09-10 16:18:53
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService{

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Autowired
    private UserBalanceMapper userBalanceMapper;


    // 注册功能
    @Override
    public RegisterResponse register(RegisterRequest registerRequest) {
        // 验证一下请求头
        String phone = registerRequest.getPhone();
        String password = registerRequest.getPassword();

        // 1. 判断手机号是否被注册。被注册返回已注册错误。
        if (isRegister(phone)){
            throw new UserException(ErrorEnum.REGISTER_ERROR);
        }


        // 2. 未注册过。到Redis里面查验证码（code）对不对得上。相等存入数据库，不相等提示验证码错误.
        String redisCode = redisTemplate.opsForValue().get(registerConstant.REGISTER_CODE + phone);
        if (redisCode == null || !redisCode.equals(registerRequest.getCode())){
            throw new CodeException(ErrorEnum.CODE_ERROR);
        }

        // 生成唯一id：雪花算法。Java封装好的包叫IdUtil。
        // 不同服务器应设置不同的 workerId,不同数据中心应设置不同的 datacenterId.
        // 这样可以确保生成的ID全局唯一.
        Snowflake snowflake = IdUtil.getSnowflake(1, 1);

        // MD5算法给用户密码加密，也是调包。
        String encrpptedPassword = DigestUtils.md5DigestAsHex(password.getBytes());

        User user = new User()
                .setUserId(String.valueOf(snowflake.nextId()))
                .setPassword(encrpptedPassword)
                .setPhone(phone)
                .setUserName(NickNameGenratorUtil.generateNickName());

        boolean isUserSave = this.save(user);
        if(!isUserSave){
            throw new DatabaseException("数据库异常：保存用户信息失败");
        }

        // 默认初始给1000块钱
        UserBalance userBalance = new UserBalance()
                .setUserId(Long.valueOf(user.getUserId()))
                .setBalance(BigDecimal.valueOf(1000))
                .setUpdatedAt(LocalDateTime.now());

        int insert = userBalanceMapper.insert(userBalance);
        if(insert <= 0){
            throw new DatabaseException("数据库异常：保存用户余额信息失败");
        }

        return new RegisterResponse().setPhone(phone); // 注册成功指返回手机号就好


    }

    // 抽取出功能：判断手机号是否被注册
    private boolean isRegister(String phone){
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("phone", phone);

        long count = this.count(queryWrapper);

        return count > 0;
    }

    // 账号密码登录功能
    @Override
    public LoginResponse login(LoginRequest request) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("phone", request.getPhone());

        User user = this.getOnly(queryWrapper, true); // true代表开启查询得到的数据超过一条就报错

        // 核对密码。先将传入的密码加密
        String password = DigestUtils.md5DigestAsHex(request.getPassword().getBytes());

        if (user == null || !user.getPassword().equals(password)){
            throw new UserException(ErrorEnum.LOGIN_ERROR);
        }

        LoginResponse response = new LoginResponse();

        // 因为response的内容和user几乎一样，因此将user 对象中的属性值复制到 response 对象中
        BeanUtils.copyProperties(user, response);

        // token明文；session服务器压力大；jwt json web token。
        // header.payload.signature
        String token = JwtUtil.generate(String.valueOf(user.getUserId()));
        response.setToken(token);
        return response;
    }

    // 手机验证码登录功能
    @Override
    public LoginCodeResponse loginCode(LoginCodeRequest request) {
        // 检查验证码是否正确
        String redisCode = redisTemplate.opsForValue().get(registerConstant.REGISTER_CODE + request.getPhone());
        if (redisCode == null || !redisCode.equals(request.getCode())){
            throw new CodeException(ErrorEnum.CODE_ERROR);
        }

        // 检查这个手机号的用户是否存在
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("phone", request.getPhone());
        User user = this.getOne(queryWrapper);
        if (user == null){
            throw new UserException(ErrorEnum.LOGIN_ERROR);
        }

        // 准备响应体
        LoginCodeResponse response = new LoginCodeResponse();
        BeanUtils.copyProperties(user, response);

        // 签发token
        String token = JwtUtil.generate(String.valueOf(user.getUserId()));
        response.setToken(token);
        return response;
    }

    // 用户更改头像
    @Override
    public UpdateAvatarResponse updateAvatar(String id, UpdateAvatarRequest request) {
        // 查询是否有这个用户
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", Long.valueOf(id));
        User user = this.getOnly(queryWrapper, true);
        if (user == null) {
            throw new UserException(ErrorEnum.NO_USER_ERROR);
        }

        user.setAvatar(request.getAvatarUrl());
        boolean isUpdate = this.updateById(user); // 根据id更新用户信息
        if (!isUpdate) {
            throw new DatabaseException(ErrorEnum.UPDATE_AVATAR_ERROR);
        }

        // 把当前user的内容复制给reponse
        UpdateAvatarResponse response = new UpdateAvatarResponse();
        BeanUtils.copyProperties(user, response);

        return response;
    }
}




