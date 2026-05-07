package com.hncu.onlineteach.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.ai.tool.annotation.ToolParam;

@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class CoursePageQueryDTO extends PageQuery{

    /**
     * 课程名
     */
    @ToolParam(required = false, description = "课程名称")
    private String name="";

    /**
     * 课程类型
     */
    @ToolParam(required = false, description = "课程分类id")
    private Integer typeId=0;




}
