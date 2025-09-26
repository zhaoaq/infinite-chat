package com.zhaoaq.infinitechat.realtimecommunicationservice.websocket;

import com.alibaba.cloud.nacos.NacosServiceManager;
import com.alibaba.nacos.api.exception.NacosException;
import com.alibaba.nacos.api.naming.NamingService;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpServerCodec;
import io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler;
import io.netty.handler.logging.LogLevel;
import io.netty.handler.logging.LoggingHandler;
import io.netty.handler.stream.ChunkedWriteHandler;
import io.netty.handler.timeout.IdleStateHandler;
import io.netty.util.NettyRuntime;
import io.netty.util.concurrent.Future;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * @program: InfiniteChat
 * @class: NettyServer
 * @description: netty的服务器类
 * @author: zhaoaq
 * @create: 2025-09-22 13:23
 **/
@Slf4j
@Configuration
@RequiredArgsConstructor
public class NettyServer {
    @Value("${netty.port}")
    private int port;

    @Value("${netty.name}")
    private String servername;

    @Autowired
    private NacosServiceManager nacosServiceManager;

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Autowired
    private final DiscoveryClient discoveryClient;

    private EventLoopGroup bossGroup = new NioEventLoopGroup(1); // 监听读事件的boss线程组，1个就够了
    private EventLoopGroup workerGroup = new NioEventLoopGroup(NettyRuntime.availableProcessors()); // 返回当前系统中可用的处理器核心


    @PostConstruct
    public void start() throws InterruptedException, UnknownHostException, NacosException {
        run();
        NamingService namingService = nacosServiceManager.getNamingService();
        namingService.registerInstance(this.servername, InetAddress.getLocalHost().getHostAddress(), this.port);
        log.info("Netty server starts successfully.");
    }
    public void run() throws InterruptedException {
        ServerBootstrap serverBootstrap = new ServerBootstrap();
        serverBootstrap.group(bossGroup, workerGroup)
                .channel(NioServerSocketChannel.class)
                .option(ChannelOption.SO_BACKLOG, 128)
                .childOption(ChannelOption.SO_KEEPALIVE, true)
                .handler(new LoggingHandler(LogLevel.INFO))
                .childHandler(new ChannelInitializer<SocketChannel>() {
                    @Override
                    protected void initChannel(SocketChannel socketChannel) throws Exception {
                        // 按照入栈的顺序处理请求
                        ChannelPipeline pipeline = socketChannel.pipeline();
                        pipeline.addLast(new IdleStateHandler(5 * 60, 0, 0));
                        pipeline.addLast(new HttpServerCodec());
                        pipeline.addLast(new ChunkedWriteHandler());
                        pipeline.addLast(new HttpObjectAggregator(8192)); // 将HTTP消息聚合成完整的消息对象，最大8KB
                        pipeline.addLast(new WebSocketTokenAuthHeader());
                        pipeline.addLast(new WebSocketServerProtocolHandler("/api/v1/netty"));
                        pipeline.addLast(new MessageInboundHandler (redisTemplate));

                    }
                });

        serverBootstrap.bind(port).sync();
    }

    @PreDestroy
    public void destroy() {
        log.info("Netty server is shutting down...");
        Future<?> future = bossGroup.shutdownGracefully();
        Future<?> future1 = workerGroup.shutdownGracefully();
        future.syncUninterruptibly();
        future1.syncUninterruptibly();
        log.info("Netty server has been shut down.关闭websocket成功。");
    }
}
