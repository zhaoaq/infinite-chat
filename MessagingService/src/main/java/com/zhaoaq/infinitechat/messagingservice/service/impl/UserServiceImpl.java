package com.zhaoaq.infinitechat.messagingservice.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhaoaq.infinitechat.messagingservice.mapper.UserMapper;
import com.zhaoaq.infinitechat.messagingservice.model.User;
import com.zhaoaq.infinitechat.messagingservice.service.UserService;
import org.springframework.stereotype.Service;

/**
 * @program: InfiniteChat
 * @class: UserServiceImpl
 * @description:
 * @author: zhaoaq
 * @create: 2025-09-29 16:37
 **/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

}
