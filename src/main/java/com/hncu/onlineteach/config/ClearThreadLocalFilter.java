package com.hncu.onlineteach.config;

import com.hncu.onlineteach.tools.UserThreadLocal;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class ClearThreadLocalFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            // 继续处理请求
            filterChain.doFilter(request, response);
        } finally {
            // 清理 ThreadLocal 中的用户信息
            UserThreadLocal.removeUser();
        }
    }
}
