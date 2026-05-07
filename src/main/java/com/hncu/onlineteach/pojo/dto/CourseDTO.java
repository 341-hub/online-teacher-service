package com.hncu.onlineteach.pojo.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseDTO {

    /**
     * 课程名
     */
    private String name;

    /**
     * 课程封面路径
     */
    private String img;

    /**
     * 课程描述
     */
    private String description;

    /**
     * 课程类型
     */
    private Integer typeId;

    /**
     * 是否收费，1：收费，2：免费
     */
    private Integer isfee;

    /**
     * 现价
     */
    private BigDecimal price;



    /**
     * 咨询手机号
     */
    private String phone;

    /**
     * 课程状态，1：未发表，2：已发布，3：禁用
     */
    private Integer status;


}
