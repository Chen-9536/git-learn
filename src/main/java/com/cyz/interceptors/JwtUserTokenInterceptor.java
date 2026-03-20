package com.cyz.interceptors;


import com.cyz.utils.JWTUtils;
import com.cyz.utils.ThreadLocalUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.aspectj.weaver.patterns.IToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Map;

@Component//自动注册成Bean，并加入IOC容器
public class JwtUserTokenInterceptor implements HandlerInterceptor {
    @Autowired
    private static RedisTemplate redisTemplate;


    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //令牌验证
        String token = request.getHeader("Authorization");
        Map<String,Object> map = ThreadLocalUtils.get();
        String id = map.get("id").toString();
        String redisToken = (String)redisTemplate.opsForValue().get(token);
        if(redisToken==null){
            throw new RuntimeException();
        }
        try {
            //验证token
            Map<String, Object> claims = JWTUtils.parseToken(redisToken);
            /*Long id = Long.valueOf(claims.get("id").toString());
            TheadLocalUtils.set(id);*/

            if (claims != null) {
                ThreadLocalUtils.set(claims);
            }else {
                response.setStatus(401);
                return false;
            }
            return true;
        }catch (Exception e){
            response.setStatus(401);
            return false;
        }
    }
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        ThreadLocalUtils.remove();
    }
}
