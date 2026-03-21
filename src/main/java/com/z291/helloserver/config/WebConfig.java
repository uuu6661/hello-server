package com.z291.helloserver.config;

import com.z291.helloserver.interceptor.AuthInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration // 核心配置类注解，极其重要（标注此类为Spring配置类）
public class WebConfig implements WebMvcConfigurer {

    @Override // 重写（覆盖父接口的方法）
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new AuthInterceptor()) // 注册自定义鉴权拦截器
                .addPathPatterns("/api/**") // 拦截/api目录下的所有请求路径
                .excludePathPatterns(
                        "/api/users/login", // 放行登录接口（保留原有放行规则）
                        "/api/users",       // 放行新增用户接口（匹配精确路径/api/users）
                        "/api/users/*"      // 放行获取用户信息接口（匹配/api/users/任意字符，如/api/users/1）
                );
    }
}