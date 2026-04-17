package com.gaoyifeng.java.base.types.design.link;

public interface ILogicHandler<T, D extends DynamicContext, R> {

    /**
     * 继续执行下一个节点
     * 设置 jump=false, proceed=true
     * @param requestParameter 请求参数
     * @param dynamicContext 动态上下文
     * @return null
     */
    default R next(T requestParameter, D dynamicContext) {
        dynamicContext.setJump(false);
        dynamicContext.setProceed(true);
        return null;
    }

    /**
     * 停止执行链路
     * 设置 jump=false, proceed=false，中断整个链路
     * @param requestParameter 请求参数
     * @param dynamicContext 动态上下文
     * @param result 返回结果
     * @return 结果
     */
    default R stop(T requestParameter, D dynamicContext, R result) {
        dynamicContext.setJump(false);
        dynamicContext.setProceed(false);
        return result;
    }

    /**
     * 跳过当前节点
     * 设置 jump=true, proceed=true
     * @param requestParameter 请求参数
     * @param dynamicContext 动态上下文
     * @param result 返回结果
     * @return 结果
     */
    default R jump(T requestParameter, D dynamicContext, R result) {
        dynamicContext.setJump(true);
        dynamicContext.setProceed(true);
        return result;
    }

    /**
     * 主处理逻辑（必须实现）
     * @param requestParameter 请求参数
     * @param dynamicContext 动态上下文
     * @return 处理结果
     * @throws Exception 处理异常
     */
    R apply(T requestParameter, D dynamicContext) throws Exception;

    /**
     * 前置处理（可选实现）
     * 在主逻辑执行前调用
     * @param requestParameter 请求参数
     * @param dynamicContext 动态上下文
     * @return 前置处理结果
     * @throws Exception 处理异常
     */
    default R applyBefore(T requestParameter, D dynamicContext) throws Exception {
        return null;
    }

    /**
     * 后置处理（可选实现）
     * 在主逻辑执行后调用（正常结束）
     * @param requestParameter 请求参数
     * @param dynamicContext 动态上下文
     * @param result 主逻辑的返回结果
     * @throws Exception 处理异常
     */
    default void applyAfter(T requestParameter, D dynamicContext, R result) throws Exception {
    }

    /**
     * 异常处理（可选实现）
     * 当主逻辑抛出异常时调用
     * @param requestParameter 请求参数
     * @param dynamicContext 动态上下文
     * @param e 异常对象
     * @throws Exception 处理异常
     */
    default void applyAfterException(T requestParameter, D dynamicContext, Exception e) throws Exception {
    }
}