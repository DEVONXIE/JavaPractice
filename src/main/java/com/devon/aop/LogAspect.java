package com.devon.aop;

import com.alibaba.fastjson2.JSONObject;
import com.devon.mapper.OperateLogMapper;
import com.devon.pojo.OperateLog;
import com.devon.utils.myJWT;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.util.Arrays;

@Slf4j
@Component
@Aspect
public class LogAspect {

    @Autowired
    private HttpServletRequest httpServletRequest;
    @Autowired
    private OperateLogMapper operateLogMapper;

    @Around("@annotation(com.devon.anno.Log)")
    public Object recordLog(ProceedingJoinPoint joinPoint) throws Throwable {

        String token = httpServletRequest.getHeader("token");
        Claims claims = myJWT.JWTParse(token);
        Integer operatorUser = (Integer) claims.get("id");

        LocalDateTime operateTime = LocalDateTime.now();

        String className = joinPoint.getTarget().getClass().toString();

        String methodName = joinPoint.getSignature().getName();

        Object[] arr = joinPoint.getArgs();
        String methodArgs = Arrays.toString(arr);

        long begin = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        String returnValue = JSONObject.toJSONString(result);

        Long costTIme = end - begin;
        OperateLog operateLog = new OperateLog(null, operatorUser, operateTime, className, methodName, methodArgs, returnValue, costTIme);

        operateLogMapper.insert(operateLog);

        log.info("日志{}", operateLog);

        return result;
    }
}
