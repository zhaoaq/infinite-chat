package com.zhaoaq.infinitechat.offlinedatastoreservice.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhaoaq.infinitechat.offlinedatastoreservice.mapper.UserSessionMapper;
import com.zhaoaq.infinitechat.offlinedatastoreservice.model.UserSession;
import com.zhaoaq.infinitechat.offlinedatastoreservice.service.UserSessionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Slf4j
public class UserSessionServiceImpl extends ServiceImpl<UserSessionMapper, UserSession> implements UserSessionService {

    @Override
    public Set<Long> findSessionIdByUserId(Long userId) {
        QueryWrapper<UserSession> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);

        List<UserSession> userSessions = this.baseMapper.selectList(queryWrapper);

        // 将 userSessions 这个 List转换为一个流（Stream），以便进行函数式操作
        // UserSession::getSessionId 是方法引用，等价于 lambda 表达式 userSession -> userSession.getSessionId()
        // Collectors.toList() - 收集到 List
        // Collectors.toSet() - 收集到 Set
        // Collectors.toMap() - 收集到 Map
        return userSessions.stream().map(UserSession::getSessionId).collect(Collectors.toSet());
    }

}

































