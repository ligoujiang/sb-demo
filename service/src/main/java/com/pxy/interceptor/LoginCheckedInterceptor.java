package com.pxy.interceptor;

import com.pxy.context.BaseContext;
import com.pxy.utils.jwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
@Component
public class LoginCheckedInterceptor implements HandlerInterceptor {
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        // 如果不是请求到Controller不拦截 直接通过
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }

        //1、从请求头中获取令牌
        String token = request.getHeader("token");
        if(token == null||token.isEmpty()){
            log.info("token is null");
            return false;
        }
        //2、校验令牌
        try {
            Claims claims = jwtUtil.parseJWT(token);
            Long empId = Long.valueOf(claims.get("userId").toString());
            //将userId存入ThreadLocal
            BaseContext.setCurrentId(empId);
            //3、通过，放行
            log.info("jwt令牌校验通过");
            return true;
        } catch (Exception ex) {
            log.info("jwt令牌校验失败");
            return false;
        }
    }
}