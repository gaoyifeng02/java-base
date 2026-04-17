package com.gaoyifeng.java.base.types.common;

/**
 * 响应常量接口，业务可自定义实现以扩展响应码
 */
public interface ResultConstant {

    /**
     * 获取响应码
     */
    String getCode();

    /**
     * 获取响应信息
     */
    String getInfo();

}
