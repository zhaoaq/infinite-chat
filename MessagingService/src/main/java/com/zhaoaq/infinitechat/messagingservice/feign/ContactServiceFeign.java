package com.zhaoaq.infinitechat.messagingservice.feign;

import com.zhaoaq.infinitechat.messagingservice.common.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * @program: InfiniteChat
 * @class: ContactServiceFeign
 * @description:
 * @author: zhaoaq
 * @create: 2025-09-27 16:27
 **/
@FeignClient(name = "ContactService") // 需要http请求的微服务名称，在naocs里面拿ContactService的返回的
public interface ContactServiceFeign {
    @GetMapping("/api/v1/contact/user")
    Result<?> getUser();

}
