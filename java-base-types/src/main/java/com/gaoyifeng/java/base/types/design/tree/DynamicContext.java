package com.gaoyifeng.java.base.types.design.tree;


import java.util.HashMap;
import java.util.Map;

public class DynamicContext {
    private final Map<String, Object> dataObjects = new HashMap<>();

    public <T> void setValue(String key, T value) {
        dataObjects.put(key, value);
    }

    public <T> T getValue(String key) {
        return (T) dataObjects.get(key);
    }
}
