package com.example.first_week;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    private final JwtUtil jwtUtil;

    public AuthInterceptor(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {
        String auth = request.getHeader("Authorization");
        if (auth == null || !auth.startsWith("Bearer ")) {
            throw new UnauthorizedException("缺少 Authorization 请求头");
        }
        String token = auth.substring(7).trim();
        try {
            Claims claims = jwtUtil.parseToken(token);
            request.setAttribute("userId", Long.valueOf(claims.getSubject()));
            request.setAttribute("username", claims.get("username", String.class));
            return true;   // 放行
        } catch (JwtException | IllegalArgumentException e) {
            // 细节只记服务端日志，不回给客户端，避免泄露内部实现
            System.err.println("[JWT 解析失败] " + e.getClass().getSimpleName() + ": " + e.getMessage());
            throw new UnauthorizedException("token 无效或已过期");
        }
    }
}
