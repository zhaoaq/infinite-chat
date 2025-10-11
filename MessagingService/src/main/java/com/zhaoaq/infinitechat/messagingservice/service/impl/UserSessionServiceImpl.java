package com.zhaoaq.infinitechat.messagingservice.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhaoaq.infinitechat.messagingservice.mapper.UserSessionMapper;
import com.zhaoaq.infinitechat.messagingservice.model.UserSession;
import com.zhaoaq.infinitechat.messagingservice.service.UserSessionService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @program: InfiniteChat
 * @class: UserSessionServiceImpl
 * @description:
 * @author: zhaoaq
 * @create: 2025-09-29 16:56
 **/
@Service
public class UserSessionServiceImpl extends ServiceImpl<UserSessionMapper, UserSession> implements UserSessionService {
    @Override
    public List<Long> getUserIdsBySessionId(Long sessionId) {
        List<UserSession> userSessionList = this.lambdaQuery().eq(UserSession::getSessionId, sessionId).list();
        return userSessionList.stream().map(UserSession::getUserId).collect(Collectors.toList());

    }
}
