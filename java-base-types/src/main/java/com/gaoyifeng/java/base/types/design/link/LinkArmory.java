package com.gaoyifeng.java.base.types.design.link;

public class LinkArmory<T, D extends DynamicContext, R> {

    /**
     * 业务链路实例
     * 持有配置好的责任链
     */
    private final BusinessLinkedList<T, D, R> logicLink;

    /**
     * 构造函数
     * 使用可变参数接收多个处理器并自动构建链路
     *
     * @param linkName 链路名称
     * @param logicHandlers 处理器数组（可变参数）
     */
    @SafeVarargs
    public LinkArmory(String linkName, ILogicHandler<T, D, R>... logicHandlers) {
        // 创建业务链路实例
        logicLink = new BusinessLinkedList<>(linkName);

        // 将所有处理器添加到链路中
        for (ILogicHandler<T, D, R> logicHandler : logicHandlers) {
            logicLink.add(logicHandler);
        }
    }

    /**
     * 获取配置好的业务链路
     * @return 业务链路实例
     */
    public BusinessLinkedList<T, D, R> getLogicLink() {
        return logicLink;
    }
}