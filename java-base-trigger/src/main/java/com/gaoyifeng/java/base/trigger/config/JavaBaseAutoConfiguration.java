package com.gaoyifeng.java.base.trigger.config;

import com.gaoyifeng.java.base.trigger.http.GlobalExceptionHandler;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;

/**
 * java-base 自动装配
 * <p>
 * 引入 java-base-trigger 依赖后，Spring Boot 自动注册框架组件。
 * 仅在 Web 应用下生效。
 */
@AutoConfiguration
@ConditionalOnWebApplication
public class JavaBaseAutoConfiguration {

    @Bean
    public GlobalExceptionHandler globalExceptionHandler() {
        return new GlobalExceptionHandler();
    }

}
