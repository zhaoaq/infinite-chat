package com.zhaoaq.infinitechat.authenticationservice.config;

import com.alibaba.fastjson.JSON;
import com.zhaoaq.infinitechat.authenticationservice.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * @program: InfiniteChat
 * @class: SourceHandler
 * @description: 配合nacos过滤器，进行请求头等的验证
 * @author: zhaoaq
 * @create: 2025-09-21 01:43
 **/
@Slf4j
@Component
public class SourceHandler implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest  request, HttpServletResponse response, Object handler) throws Exception{
        String header = request.getHeader("X-Request-Source");
        if (!"InfiniteChat-GateWay".equals(header)){
            refuseResult(response);
            return false;
        }
        return true;
    }

    public void refuseResult(HttpServletResponse httpServletResponse) throws Exception{
        httpServletResponse.setContentType("text/html;charset=UTF-8");
        httpServletResponse.setCharacterEncoding("UTF-8");
        httpServletResponse.setStatus(HttpStatus.FORBIDDEN.value());
        Result<Object> result = new Result<>().setCode(40301).setMessage("非法请求来源");
        httpServletResponse.getWriter().print(JSON.toJSONString(result));
        httpServletResponse.getWriter().flush();
    }
}
