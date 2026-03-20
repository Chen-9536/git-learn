package com.cyz.config;

import com.cyz.interceptors.JwtUserTokenInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    private JwtUserTokenInterceptor jwtUserTokenInterceptor;

    public void addInterceptors(InterceptorRegistry registry){
        //放行登录接口和注册接口
        registry.addInterceptor(jwtUserTokenInterceptor)
                .addPathPatterns("/user/**")
                .excludePathPatterns("/user/user/login","/user/user/register");//设置排除拦截路径

    }

}
