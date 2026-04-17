package com.gaoyifeng.java.base.types.design.tree;

public interface StrategyHandler<T, D extends DynamicContext, R> {

    // 默认策略（空实现）
    StrategyHandler DEFAULT = (T, D) -> null;

    // 默认的继续执行方法
    default R proceed(T requestParameter, D dynamicContext) {
        return null;
    }

    // 核心抽象方法：策略处理逻辑
    R apply(T requestParameter, D dynamicContext) throws Exception;
}