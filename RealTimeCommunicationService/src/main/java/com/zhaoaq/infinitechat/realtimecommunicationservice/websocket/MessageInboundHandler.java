package com.zhaoaq.infinitechat.realtimecommunicationservice.websocket;


import cn.hutool.json.JSONUtil;
import com.zhaoaq.infinitechat.realtimecommunicationservice.constants.MessageTpyeEnum;
import com.zhaoaq.infinitechat.realtimecommunicationservice.constants.UserConstants;
import com.zhaoaq.infinitechat.realtimecommunicationservice.exception.MessageTypeException;
import com.zhaoaq.infinitechat.realtimecommunicationservice.model.ACKData;
import com.zhaoaq.infinitechat.realtimecommunicationservice.model.LogOutData;
import com.zhaoaq.infinitechat.realtimecommunicationservice.model.MessageDTO;
import com.zhaoaq.infinitechat.realtimecommunicationservice.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler;
import io.netty.handler.timeout.IdleStateEvent;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.net.InetAddress;

/**
 * @program: InfiniteChat
 * @class: MessageInboundHandler
 * @description:
 * @author: zhaoaq
 * @create: 2025-09-22 15:14
 **/
@Slf4j
@Sharable // 这个类可以供全局共享
@AllArgsConstructor
public class MessageInboundHandler extends SimpleChannelInboundHandler<TextWebSocketFrame> {

    private StringRedisTemplate redisTemplate;
    
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, TextWebSocketFrame msg) throws Exception {
        log.info("接收到消息：{}", msg.text());

        MessageDTO messageDTO = JSONUtil.toBean(msg.text(), MessageDTO.class);// 将json字符串转为java对象,MessageDTO.class判断消息类型
        // ACK
        // HEART_BEAT
        // LOG_OUT

        MessageTpyeEnum messageTpye = MessageTpyeEnum.of(messageDTO.getType());

        switch(messageTpye){
            case ACK:
                processACK(messageDTO);
                break;
            case HEART_BEAT:
                processHeartBeat(ctx, messageDTO);
                break;
            case LOG_OUT:
                processLogOut(ctx, messageDTO);
                offline(ctx);
                break;
            default:
                processIllegal(messageDTO);
        }
    }

    private void processACK(MessageDTO msg){
        // 处理客户端成功返回的数据
        ACKData ackData = JSONUtil.toBean(msg.getData().toString(), ACKData.class);
        log.info("ackData:{}", ackData);
        log.info("收到ACK,消息推送成功");
    }

    private void processLogOut(ChannelHandlerContext ctx, MessageDTO msg){
        LogOutData logOutData = JSONUtil.toBean(msg.getData().toString(), LogOutData.class);
        Integer userUuid = logOutData.getUserUuid();
        // 处理用户退出登录
        log.info("请求断开用户{}的连接...", userUuid);
        offline(ctx);
        log.info("断开连接成功！");
    }

    private void processHeartBeat(ChannelHandlerContext ctx, MessageDTO msg){
        log.info("收到心跳包");

        // 创建一个新的MessageDTO对象, 设置消息类型为心跳响应(HEART_BEAT)
        MessageDTO messageDTO = new MessageDTO();
        messageDTO.setType(MessageTpyeEnum.HEART_BEAT.getCode());

        // 将消息对象转换为JSON字符串,封装成TextWebSocketFrame（WebSocket文本帧）
        // 通过channel().writeAndFlush()发送回客户端
        TextWebSocketFrame frame = new TextWebSocketFrame(JSONUtil.toJsonStr(messageDTO));
        ctx.channel().writeAndFlush(frame);
    }

    private void processIllegal(MessageDTO msg){
        throw new MessageTypeException("不支持的消息格式");
    }

    // 管道关闭时调用
    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        offline(ctx);
        super.channelInactive(ctx); // 调用父类方法，继续事件传播
    }

    // 管道打开时调用
    @Override
    public void channelActive(ChannelHandlerContext ctx) throws Exception {
        log.info("Websocket建立");
        log.info("用户上线：{}", ctx.channel().id().asLongText());
    }

    // 触发事件
    @Override
    public void  userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
        // 处理心跳
        if (evt instanceof IdleStateEvent){
            IdleStateEvent event = (IdleStateEvent) evt;

            switch (event.state()){
                case READER_IDLE:
                    // 客户端的远程地址（IP和端口）通过Channel获取对应的用户标识
                    log.info("读空闲超时，关闭连接...{}, 用户id{}", ctx.channel().remoteAddress(), ChannelManager.getUserByChannel(ctx.channel()));
                    offline(ctx);
                    break;
                case WRITER_IDLE:
                    log.info("写空闲超时，关闭连接......");
                case ALL_IDLE:
                    log.info("读写空闲超时，关闭连接......");
            }
        }

        // 处理握手，协议升级
        // instanceof 操作符 ：用于检查对象是否是指定类或其子类的实例
        if (evt instanceof WebSocketServerProtocolHandler.HandshakeComplete){
            String token = NettyUtils.getAttr(ctx.channel(), NettyUtils.TOKEN);
            String userUuid = NettyUtils.getAttr(ctx.channel(), NettyUtils.UID);

            // 验证token,不通过则关闭
            if (!validateToken(userUuid, token)){
                log.info("Token invalid");
                ctx.close();
                return;
            }

            // 将登录信息放入到 redis，用户与 netty 服务器的映射
            redisTemplate.opsForValue().set(UserConstants.USER_SESSION + userUuid, InetAddress.getLocalHost().getHostAddress());

            // 如果用户已登录，断开之前的连接并拒绝新的连接
            // 避免同一账号多地同时登录
            Channel channel = ChannelManager.getChannelByUserUuid(userUuid);
            if (channel != null){
                ChannelManager.removeUserChannel(userUuid);
                ChannelManager.removeChannelUser( channel);
                ctx.close();
            }

            // 将新的channel放入其中
            ChannelManager.addUserChannel(userUuid, ctx.channel());
            ChannelManager.addChannelUser(userUuid, ctx.channel());
            log.info("客户连接成功，用户ID：{}, userUuid + 管道地址：" + ctx.channel().remoteAddress());


        }


        log.info("用户下线：{}", ctx.channel().id().asLongText());
    }

    public void offline(ChannelHandlerContext ctx){
        // 通过channel获取对应的用户标识
        String userUuid = ChannelManager.getUserByChannel(ctx.channel());

        try{
            // 把用户和管道的映射删掉
            // 删除Channel到用户UUID的映射
            ChannelManager.removeChannelUser(ctx.channel());
            // 删除用户UUID到Channel的映射
            if (userUuid != null){
                ChannelManager.removeUserChannel(userUuid);
                log.info("客户端关闭连接userId:{}， 客户地址为：{}", userUuid, ctx.channel().remoteAddress());
            }
        } catch (Exception e){
            log.error("处理退出登录异常", e);
        } finally {
            // 关闭管道
            if(ctx.channel() != null){
                ctx.channel().close();
            }
            // 删除redis中的用户信息
            redisTemplate.delete(UserConstants.USER_SESSION + userUuid);
        }
    }

    // 验证token
    private boolean validateToken(String userUuid, String token){
        Claims claims = JwtUtil.parse(token);
        String userId = claims.getSubject();
//        if (userId == null || !userId.equals(userUuid)){
//            return false;
//        }
//        return true;
        return userId != null && userId.equals(userUuid);
    }

    // netty自带的异常，第二个参数是上文所有抛出来的异常
    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        log.error("捕获到异常：", cause);

        try{
            offline(ctx);
        } catch (Exception e){
            log.error("下线失败,关闭管道失败", e);
        }
    }
}
