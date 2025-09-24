package com.zhaoaq.infinitechat.realtimecommunicationservice.websocket;

import io.netty.channel.ChannelHandler.Sharable;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.codec.http.FullHttpMessage;
import io.netty.handler.codec.http.FullHttpRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Optional;

/**
 * @program: InfiniteChat
 * @class: WebSocketTokenAuthHeader
 * @description: WebSocket连接时进行Token认证的处理器
 * @author: zhaoaq
 * @create: 2025-09-24 01:15
 **/
@Slf4j
@RequiredArgsConstructor
@Sharable
// 在WebSocket握手阶段检查客户端提供的认证信息；验证用户身份合法性；继承ChannelInboundHandlerAdapter，作为Netty处理链中的一个入站处理器
public class WebSocketTokenAuthHeader extends ChannelInboundHandlerAdapter {
    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
        // 检查是否是HTTP请求消息（WebSocket握手使用HTTP协议）
        if (msg instanceof FullHttpMessage){
            FullHttpRequest request = (FullHttpRequest) msg;

            // Optional的使用。避免空指针异常
            // .map(CharSequence::toString)：如果值存在，将其转换为String类型
            // .orElse("")：如果值不存在（null），则返回空字符串
            String userUuid = Optional.ofNullable(request.headers().get("userUuid"))
                    .map(CharSequence::toString)
                    .orElse( "");
            String token = Optional.ofNullable(request.headers().get("token"))
                    .map(CharSequence::toString)
                    .orElse("");

            // 将用户信息存储在Channel的属性中
            NettyUtils.setAttr(ctx.channel(), NettyUtils.UID, userUuid);
            NettyUtils.setAttr(ctx.channel(), NettyUtils.TOKEN, token);

            // // 移除自身并传递消息
            ctx.pipeline().remove(this);
            ctx.fireChannelRead(request);
        } else {
            // 🥇消息传给下一个处理器
            ctx.fireChannelRead(msg);
        }
    }
}
