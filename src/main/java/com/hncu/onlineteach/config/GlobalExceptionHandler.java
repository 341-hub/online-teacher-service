package com.hncu.onlineteach.config;

import com.hncu.onlineteach.pojo.vo.Result;
import io.swagger.v3.oas.annotations.Hidden;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
@Slf4j
@Hidden
public class GlobalExceptionHandler {

    @ExceptionHandler(NullPointerException.class)
    public Result<?> handleNullPointerException(NullPointerException e) {
        log.error("空指针异常", e);
        return Result.fail("系统内部错误：" + e.getMessage());
    }

    /**
     * 处理方法安全注解 (@PreAuthorize / @PostAuthorize) 权限不足
     */
    @ExceptionHandler(AuthorizationDeniedException.class)
    public Result<?> handleAuthorizationDenied(AuthorizationDeniedException e, HttpServletRequest request) {
        // 获取请求方法和路径
        String method = request.getMethod();
        String uri = request.getRequestURI();
        // 如果需要包含 Context Path，可以使用 request.getRequestURL()
        // StringBuffer url = request.getRequestURL();

        log.error("权限不足 - 请求方式: {}, 接口路径: {}", method, uri, e);
        // 也可将路径信息返回给前端（生产环境建议隐藏细节）
        return Result.fail("权限不足，您没有访问该资源的权限");
    }


    @ExceptionHandler(Exception.class)
    public Result<?> handleException(Exception e) {
        log.error("系统内部错误", e);
        return Result.fail("系统内部错误：" + e.getMessage());
    }



}