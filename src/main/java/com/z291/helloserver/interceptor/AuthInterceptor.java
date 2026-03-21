package com.z291.helloserver.interceptor;

import org.springframework.web.servlet.HandlerInterceptor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 鉴权拦截器（实现Spring MVC的拦截器接口）
 */
public class AuthInterceptor implements HandlerInterceptor {

    /**
     * 前置拦截方法（请求到达控制器前执行）
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 尝试从HTTP请求头中获取名为"Authorization"的令牌信息
        String token = request.getHeader("Authorization");

        // 如果请求头中未携带Token，直接拦截，不转发至控制器（Controller）
        if (token == null || token.isEmpty()) {
            // 设置响应内容类型为JSON，编码为UTF-8，确保前端正常解析
            response.setContentType("application/json;charset=UTF-8");
            // 构造401状态码的JSON错误响应，返回给前端
            String errorJson = "{\"code\": 401,\"msg\":\"登录凭证已缺失，请重新登录\"}";
            // 将错误JSON写入响应体并返回
            response.getWriter().write(errorJson);
            return false; // 返回false表示拦截该请求，不继续向下执行
        }

        return true; // 令牌存在且有效，返回true放行该请求
    }
}