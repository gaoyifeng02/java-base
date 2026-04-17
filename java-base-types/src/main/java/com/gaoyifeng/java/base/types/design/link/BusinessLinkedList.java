package com.gaoyifeng.java.base.types.design.link;

import java.util.LinkedList;

public class BusinessLinkedList<T, D extends DynamicContext, R>
        extends LinkedList<ILogicHandler<T, D, R>>  // 直接继承
        implements ILogicHandler<T, D, R> {

    private final String name;

    public BusinessLinkedList(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public R apply(T requestParameter, D dynamicContext) throws Exception {
        // 可以直接用增强 for 循环（因为继承了 LinkedList，实现了 Iterable）
        for (ILogicHandler<T, D, R> handler : this) {
            try {
                R applyBefore = handler.applyBefore(requestParameter, dynamicContext);
                if (!dynamicContext.isProceed()) {
                    handler.applyAfter(requestParameter, dynamicContext, applyBefore);
                    return applyBefore;
                }

                if (dynamicContext.isJump()) {
                    continue;
                }

                R apply = handler.apply(requestParameter, dynamicContext);
                if (!dynamicContext.isProceed()) {
                    handler.applyAfter(requestParameter, dynamicContext, apply);
                    return apply;
                }

            } catch (Exception e) {
                handler.applyAfterException(requestParameter, dynamicContext, e);
                throw e;
            }
        }
        throw new RuntimeException("责任链执行完毕，但没有任何处理器返回结果");
    }
}