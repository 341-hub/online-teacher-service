package com.hncu.onlineteach.pojo.vo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseDetailVO {
    private Integer id;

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
     * 现价
     */
    private BigDecimal price;

    /**
     * 咨询手机号
     */
    private String phone;

    private Integer status;


    /**
     * 创建人id
     */
    private Integer createBy;

    private String username;

    /**
     * 课程类型
     */
    private Integer typeId;

    private String type;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;
}
