package com.devon.interceptor;

import com.alibaba.fastjson2.JSONObject;
import com.devon.pojo.Result;
import com.devon.utils.myJWT;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Slf4j
@Component
public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest hsr, HttpServletResponse response, Object handler) throws Exception {
        String url = hsr.getRequestURL().toString();
        if (url.contains("/login")) {
            return true;
        }

        String jwt = hsr.getHeader("token");
        if (!StringUtils.hasLength(jwt)) {
            log.info("没有登陆令牌");
            Result error = Result.error("NOT_LOGIN");
            String jsonString = JSONObject.toJSONString(error);
            response.getWriter().write(jsonString);
            return false;

        }
        try {
            myJWT.JWTParse(jwt);
        } catch (Exception e) {
            log.info("没有登陆令牌");
            Result error = Result.error("NOT_LOGIN");
            String jsonString = JSONObject.toJSONString(error);
            response.getWriter().write(jsonString);
            return false;
        }

        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {
        System.out.println("PostHandle");
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
        System.out.println("AfterCompletion");
    }
}
