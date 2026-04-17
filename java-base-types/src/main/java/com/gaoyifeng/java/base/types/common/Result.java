package com.gaoyifeng.java.base.types.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 统一响应包装类
 *
 * @param <T> 数据类型
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {

    private String code;
    private String info;
    private T data;

    /**
     * 成功（带数据）
     */
    public static <T> Result<T> success(T data) {
        return build(ResponseCode.SUCCESS, data);
    }

    /**
     * 成功（无数据）
     */
    public static <T> Result<T> success() {
        return build(ResponseCode.SUCCESS, null);
    }

    /**
     * 失败（使用标准响应码）
     */
    public static <T> Result<T> fail(ResponseCode responseCode) {
        return build(responseCode, null);
    }

    /**
     * 失败（使用自定义常量）
     */
    public static <T> Result<T> fail(ResultConstant constant) {
        return build(constant, null);
    }

    /**
     * 失败（使用自定义常量，覆盖信息）
     */
    public static <T> Result<T> fail(ResultConstant constant, String overrideInfo) {
        return Result.<T>builder()
                .code(constant.getCode())
                .info(overrideInfo)
                .data(null)
                .build();
    }

    /**
     * 通用构建
     */
    public static <T> Result<T> build(ResultConstant constant, T data) {
        return Result.<T>builder()
                .code(constant.getCode())
                .info(constant.getInfo())
                .data(data)
                .build();
    }

}
