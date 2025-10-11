package com.zhaoaq.infinitechat.messagingservice.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhaoaq.infinitechat.messagingservice.mapper.SessionMapper;
import com.zhaoaq.infinitechat.messagingservice.model.Session;
import com.zhaoaq.infinitechat.messagingservice.service.SessionService;
import org.springframework.stereotype.Service;

/**
 * @program: InfiniteChat
 * @class: SessionServiceImpl
 * @description:
 * @author: zhaoaq
 * @create: 2025-09-29 16:34
 **/
@Service
public class SessionServiceImpl extends ServiceImpl<SessionMapper, Session> implements SessionService {
}
