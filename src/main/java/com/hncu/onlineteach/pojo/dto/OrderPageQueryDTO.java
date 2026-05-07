package com.hncu.onlineteach.pojo.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderPageQueryDTO extends PageQuery{

    /**
     * 课程id
     */
    private Integer courseId;

    /**
     * 用户id
     */
    private Integer userId;
}
