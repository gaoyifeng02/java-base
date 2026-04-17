package com.gaoyifeng.java.base.types.design.tree;

public abstract class AbstractStrategyRouter<T, D extends DynamicContext, R>
        implements StrategyMapper<T, D, R>, StrategyHandler<T, D, R> {

    protected StrategyHandler<T, D, R> defaultStrategyHandler = StrategyHandler.DEFAULT;

    public R router(T requestParameter, D dynamicContext) throws Exception {
        // 1. 获取策略处理器
        StrategyHandler<T, D, R> strategyHandler = get(requestParameter, dynamicContext);

        // 2. 如果找到了，执行该策略
        if (null != strategyHandler)
            return strategyHandler.apply(requestParameter, dynamicContext);

        // 3. 如果没找到，执行默认策略
        return defaultStrategyHandler.apply(requestParameter, dynamicContext);
    }
}