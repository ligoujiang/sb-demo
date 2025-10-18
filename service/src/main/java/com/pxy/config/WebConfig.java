package com.pxy.config;

import com.pxy.interceptor.LoginCheckedInterceptor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Slf4j
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    LoginCheckedInterceptor loginCheckedInterceptor;
    public void addInterceptors(InterceptorRegistry registry){
        log.info("开始注册自定义拦截器...");
        //registry.addInterceptor(loginCheckedInterceptor).addPathPatterns("/**");
        registry.addInterceptor(loginCheckedInterceptor).addPathPatterns("/user/**")
                .excludePathPatterns("/user/hello","/user/register","/user/login","/user/getCode"); //排除拦截路径
    }

}