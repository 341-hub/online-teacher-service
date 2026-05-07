package com.hncu.onlineteach.pojo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryVO {

    private Integer id;

    /**
     * 分类名
     */
    private String name;

    /**
     * 父类id
     */
    private Integer parentId;

    List<CategoryVO> list;
}
