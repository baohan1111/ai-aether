package com.aether.core.exception;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

/**
 * 全局异常处理器
 * 遵循《阿里巴巴 Java 开发手册》规范
 *
 * @author Antigravity
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理所有未捕获的业务异常
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse handleAllExceptions(Exception e) {
        log.error("系统发生未处理异常: ", e);
        return new ErrorResponse("ERR_SYSTEM_INTERNAL", "ai-Aether 核心引擎负载异常，请稍后重试", e.getMessage());
    }

    /**
     * 自定义业务异常 (示例)
     */
    @ExceptionHandler(AetherBusinessException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleBusinessException(AetherBusinessException e) {
        log.warn("业务执行受阻: code={}, message={}", e.getErrorCode(), e.getMessage());
        return new ErrorResponse(e.getErrorCode(), e.getMessage(), null);
    }

    /**
     * 统一错误响应结构
     */
    @Data
    public static class ErrorResponse {
        private final String code;
        private final String message;
        private final String details;
        private final LocalDateTime timestamp = LocalDateTime.now();

        public ErrorResponse(String code, String message, String details) {
            this.code = code;
            this.message = message;
            this.details = details;
        }
    }
}
