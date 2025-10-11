package com.zhaoaq.infinitechat.messagingservice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zhaoaq.infinitechat.messagingservice.model.UserSession;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @program: InfiniteChat
 * @class: UserSessionService
 * @description: 针对user_session表的操作
 * @author: zhaoaq
 * @create: 2025-09-29 11:26
 **/
@Service
public interface UserSessionService extends IService<UserSession> {
    // 通过sessionId查询群聊内所有用户的id
    List<Long> getUserIdsBySessionId(Long sessionId);
}
