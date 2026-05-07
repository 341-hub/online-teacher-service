package com.hncu.onlineteach.pojo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageResult<T>{
    // 分页起始索引
    private long pageIndex;

    // 分页大小
    private long pageSize;

    // 数据总条数
    private long total;
    // 数据集合
    private List<T> list;
}