package com.zhaoaq.infinitechat.realtimecommunicationservice.websocket;


import io.netty.channel.Channel;

import java.util.concurrent.ConcurrentHashMap;

/**
 * @program: InfiniteChat
 * @class: ChannelManager
 * @description: 维护一个双向信息通道，增删查用户和管道
 * @author: zhaoaq
 * @create: 2025-09-22 18:01
 **/
public class ChannelManager {

    // 通过用户获取管道
    private static final ConcurrentHashMap<String, Channel> USER_CHANNEL_MAP = new ConcurrentHashMap<String, Channel>();

    // 通过管道获取用户
    private static final ConcurrentHashMap<Channel, String> CHANNEL_USER_MAP = new ConcurrentHashMap<Channel, String>();

    // 添加用户
    public static void addUserChannel(String userUuid, Channel channel) {
        USER_CHANNEL_MAP.put(userUuid, channel);
    }

    // 删除用户
    public static void removeUserChannel(String userUuid) {
        USER_CHANNEL_MAP.remove(userUuid);
    }

    // 通过用户ID获取用户
    public static Channel getChannelByUserUuid(String userUuid) {
        return USER_CHANNEL_MAP.get(userUuid);
    }



    // 添加管道
    public static void addChannelUser(String userUuid, Channel channel) {
        CHANNEL_USER_MAP.put(channel, userUuid);
    }

    // 删除管道
    public static void removeChannelUser(Channel channel) {
        CHANNEL_USER_MAP.remove(channel);
    }

    // 通过管道获取用户
    public static String getUserByChannel(Channel channel) {
        return CHANNEL_USER_MAP.get(channel);
    }
}
