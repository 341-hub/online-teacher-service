package com.hncu.onlineteach.config;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hncu.onlineteach.mapper.UsersMapper;
import com.hncu.onlineteach.pojo.entity.Users;
import com.hncu.onlineteach.tools.JwtUtils;
import com.hncu.onlineteach.tools.UserThreadLocal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Autowired
    private UsersMapper usersMapper;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // 跳过登录接口和 Swagger/Knife4j 相关路径的 token 验证
        String requestURI = request.getRequestURI();

//        filterChain.doFilter(request,response);


        if (requestURI.equals("/api/auth/login") ||
            requestURI.startsWith("/api/auth/register") ||
            requestURI.startsWith("/swagger-ui/") ||
            requestURI.startsWith("/ai/") ||
            requestURI.startsWith("/alipay/") ||
            requestURI.startsWith("/orders/") ||
            requestURI.startsWith("/v3/api-docs/") ||
            requestURI.startsWith("/webjars") ||
            requestURI.equals("/doc.html")) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            // 从请求头中获取 token
            String authorizationHeader = request.getHeader("Authorization");
            String token = null;
            String username = null;

            // 检查请求头是否包含 Bearer 令牌
            if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
                token = authorizationHeader.substring(7);
                log.info(token);
                username = jwtUtils.getUsernameFromToken(token);
            }

            // 如果 token 有效且用户未认证
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                // 从数据库中加载用户信息
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);

                // 验证 token
                if (jwtUtils.validateToken(token)) {
                    // 创建认证令牌
                    UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                            userDetails, null, userDetails.getAuthorities());
                    authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    // 设置认证信息到安全上下文
                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);

                    // 从数据库中获取完整的用户信息
                    Users user = usersMapper.selectOne(new LambdaQueryWrapper<Users>()
                            .eq(Users::getUsername, username));

                    // 存储用户信息到 ThreadLocal
                    UserThreadLocal.setUser(user);
                    // 继续过滤链
                    filterChain.doFilter(request, response);
                    return;
                }
            }
            // 如果用户名不为空但token验证失败，说明token无效，返回403禁止访问
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"error\":\"Invalid token\",\"message\":\"Access forbidden\"}");
            return;


        } catch (Exception e) {
            // 检查是否是认证相关的异常
            if (e instanceof io.jsonwebtoken.JwtException || e instanceof UsernameNotFoundException) {
                // 认证相关的异常返回 403 错误
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                response.setContentType("application/json");
                response.getWriter().write("{\"error\": \"Access denied\"}");
                return;
            } else {
                // 系统逻辑错误继续向上抛出
                throw e;
            }
        }
    }
}
