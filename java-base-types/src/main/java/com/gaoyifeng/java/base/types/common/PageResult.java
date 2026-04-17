package com.gaoyifeng.java.base.types.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;
import java.util.Collections;

/**
 * 分页数据封装，作为 Result 的 data 使用
 *
 * @param <T> 数据项类型
 */
@Data
@Builder
@NoArgsConstructor
public class PageResult<T> {

    /**
     * 总条数
     */
    private Long total;

    /**
     * 当前页码
     */
    private Integer pageNo;

    /**
     * 每页大小
     */
    private Integer pageSize;

    /**
     * 当前页数据
     */
    private Collection<T> result;

    /**
     * 便捷构造
     */
    public PageResult(Long total, Integer pageNo, Integer pageSize, Collection<T> result) {
        this.total = total;
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.result = result != null ? result : Collections.emptyList();
    }

}
