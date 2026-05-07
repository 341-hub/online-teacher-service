package com.hncu.onlineteach.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data

@AllArgsConstructor
@NoArgsConstructor
public class TeachplanDTO {
    /**
     * 课程计划标题
     */
    private String title;

    private String detail;

    /**
     * 父节点id
     */
    private Integer parentId;

    /**
     * 课程id
     */
    private Integer courseId;

}
