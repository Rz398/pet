package com.rs.e_onboarding.config;


//创建一个拦截器 过滤器


import com.rs.e_onboarding.Utils.JWT;
import com.rs.e_onboarding.Utils.Treader;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Map;

//注入容器内
@Component
public class LoginInterceptor implements HandlerInterceptor {
//    @Autowired
//    private StringRedisTemplate stringRedisTemplate;

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response, Object handler)
            throws Exception {

        //令牌验证
        String token = request.getHeader("Authorization");
        //验证token
        try {
            //从redis中获取相同的token
//            ValueOperations<String, String> operations = stringRedisTemplate.opsForValue();
//            String redisToken = operations.get(token);
            if (token == null) {
                throw new RuntimeException();
            }
            Map<String, Object> claims = JWT.parseToken(token);
            //把业务数据存储到ThreadLocal中
            Treader.set(claims);

            //当值为true就放行
            return true;

        } catch (Exception e) {
            //http响应状态码为401
            //设置状态码为401
            response.setStatus(401);
            //禁止通过
            return false;
        }

    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        //清空TreadLocal数据
        Treader.remove();
    }
}
