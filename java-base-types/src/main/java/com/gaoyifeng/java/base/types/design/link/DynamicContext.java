package com.gaoyifeng.java.base.types.design.link;

import java.util.HashMap;
import java.util.Map;

public class DynamicContext {

    /**
     * 节点放行标识
     * true = 继续执行下一个节点
     * false = 中断整个链路执行
     */
    private boolean proceed;

    /**
     * 跳过当前节点
     * true = 跳过当前节点的apply()方法，直接进入下一个节点
     * false = 正常执行当前节点
     */
    private boolean jump;

    /**
     * 默认构造函数
     * 默认状态：继续执行，不跳过
     */
    public DynamicContext() {
        this.proceed = true;
        this.jump = false;
    }

    /**
     * 存储共享数据的Map
     * key-value形式存储任意类型数据
     */
    private final Map<String, Object> dataObjects = new HashMap<>();

    /**
     * 向上下文中设置值
     * @param key 键
     * @param value 值
     */
    public <T> void setValue(String key, T value) {
        dataObjects.put(key, value);
    }

    /**
     * 从上下文中获取值
     * @param key 键
     * @return 值
     */
    public <T> T getValue(String key) {
        return (T) dataObjects.get(key);
    }

    public boolean isProceed() {
        return proceed;
    }

    public void setProceed(boolean proceed) {
        this.proceed = proceed;
    }

    public boolean isJump() {
        return jump;
    }

    public void setJump(boolean jump) {
        this.jump = jump;
    }
}
