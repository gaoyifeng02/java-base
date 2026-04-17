package com.gaoyifeng.java.base.trigger.http;

import com.gaoyifeng.java.base.types.common.ResponseCode;
import com.gaoyifeng.java.base.types.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器
 * <p>
 * 捕获所有异常并转换为统一的 Result 响应格式。
 * 由 {@link com.gaoyifeng.java.base.trigger.config.JavaBaseAutoConfiguration} 自动注册，
 * 业务项目无需手动配置。
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 兜底 - 未知异常，需要 error 日志
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result<Void> handleException(Exception e) {
        log.error("系统异常", e);
        return Result.fail(ResponseCode.INTERNAL_ERROR);
    }

}
