package com.gaoyifeng.java.base.types.common;

/**
 * 标准响应码枚举
 */
public enum ResponseCode implements ResultConstant {

    SUCCESS("0000", "成功"),
    FAIL("E0001", "失败"),
    UNAUTHORIZED("E0002", "未授权"),
    PARAM_ERROR("E0003", "参数错误"),
    NOT_FOUND("E0004", "数据不存在"),
    DUPLICATE("E0005", "数据已存在"),
    TOO_MANY_REQUESTS("E0006", "请求过于频繁"),
    INTERNAL_ERROR("E9999", "系统异常"),

    ;

    private final String code;
    private final String info;

    ResponseCode(String code, String info) {
        this.code = code;
        this.info = info;
    }

    @Override
    public String getCode() {
        return code;
    }

    @Override
    public String getInfo() {
        return info;
    }

}
