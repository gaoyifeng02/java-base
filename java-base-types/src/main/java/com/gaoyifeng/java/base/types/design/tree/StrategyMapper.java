package com.gaoyifeng.java.base.types.design.tree;

public interface StrategyMapper<T, D extends DynamicContext, R> {

    /**
     * 获取待执行策略
     * @param requestParameter 入参
     * @param dynamicContext   上下文
     * @return 返参
     */
    StrategyHandler<T, D, R> get(T requestParameter, D dynamicContext) throws Exception;
}
