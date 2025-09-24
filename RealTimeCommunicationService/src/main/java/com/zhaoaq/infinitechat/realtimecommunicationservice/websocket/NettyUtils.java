package com.zhaoaq.infinitechat.realtimecommunicationservice.websocket;

import io.netty.channel.Channel;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import io.netty.util.AttributeKey;
import lombok.extern.slf4j.Slf4j;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.util.Attribute;


/**
 * @program: InfiniteChat
 * @class: NettyUtils
 * @description: netty相关工具类
 * @author: zhaoaq
 * @create: 2025-09-24 00:53
 **/
@Slf4j
@Sharable
public class NettyUtils {
    // 定义了三个属性键
    public static AttributeKey<String> TOKEN = AttributeKey.valueOf("token");

    public static AttributeKey<String> UID = AttributeKey.valueOf("userUuid");

    public static AttributeKey<WebSocketServerHandshaker> HANDSHAKER_ATTR_KEY = AttributeKey.valueOf(WebSocketServerHandshaker.class, "HANDSHAKER");

    // 在握手阶段将用户token和userUuid存储到Channel属性中
    public static <T> void setAttr(Channel channel, AttributeKey<T> attributekey, T data){
        Attribute<T> attr = channel.attr(attributekey);
        attr.set(data);
    }

    public static <T> T getAttr(Channel channel, AttributeKey<T> key){
        return channel.attr(key).get();
    }
}
