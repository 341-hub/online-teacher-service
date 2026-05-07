package com.hncu.onlineteach.pojo.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 
 * </p>
 *
 * @author luo
 * @since 2026-01-21
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("audit")
public class Audit implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private String courseId;

    private String courseName;
    private Integer auditBy;

    /**
     * 课程状态，1：新建，2：审核中，3：审核通过，4：审核未通过
     */
    private Integer status;

    private String comment;

    private Integer createBy;
    private LocalDateTime createTime;

    private LocalDateTime updateTime;




}
