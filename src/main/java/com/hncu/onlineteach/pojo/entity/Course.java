package com.hncu.onlineteach.pojo.entity;

import java.math.BigDecimal;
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
 * @since 2026-01-19
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("course")
public class Course implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 课程id
     */
    @TableId(value = "id", type = IdType.AUTO)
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

    /**
     * 创建人id
     */
    private Integer createBy;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;


}
