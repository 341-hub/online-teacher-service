package com.hncu.onlineteach.pojo.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuditDTO {


    private String courseId;

    /**
     * 课程状态，1：新建，2：审核中，3：审核通过，4：审核未通过
     */
    private Integer status;

    private String comment;

    private String courseName;

}
