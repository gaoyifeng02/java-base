package com.gaoyifeng.java.base.types.exception;

import com.gaoyifeng.java.base.types.common.ResponseCode;
import com.gaoyifeng.java.base.types.common.ResultConstant;
import lombok.Getter;

/**
 * 基础异常，框架级统一异常基类
 * <p>
 * 业务项目可继承此类扩展自定义异常（如 BizException、AuthException 等），
 * 配合 GlobalExceptionHandler 自动转换为统一的 Result 响应。
 */
@Getter
public class BaseException extends RuntimeException {

    private final String code;
    private final String info;

    public BaseException(ResponseCode responseCode) {
        super(responseCode.getInfo());
        this.code = responseCode.getCode();
        this.info = responseCode.getInfo();
    }

    public BaseException(ResponseCode responseCode, String overrideInfo) {
        super(overrideInfo);
        this.code = responseCode.getCode();
        this.info = overrideInfo;
    }

    public BaseException(ResultConstant constant) {
        super(constant.getInfo());
        this.code = constant.getCode();
        this.info = constant.getInfo();
    }

    public BaseException(ResultConstant constant, String overrideInfo) {
        super(overrideInfo);
        this.code = constant.getCode();
        this.info = overrideInfo;
    }

}
