package com.hncu.onlineteach.pojo.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.time.LocalDateTime;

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
@TableName("media")
public class Media implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 文件的md5值
     */
    @TableId(value = "id", type = IdType.AUTO)
    private String id;

    /**
     * 文件名
     */
    private String filename;

    /**
     * 文件类型
     */
    private String fileType;

    /**
     * 文件存储的桶
     */
    private String bucket;

    /**
     * 文件存储的路径
     */
    private String filePath;

    /**
     * 文件大小
     */
    private Long fileSize;

    private Integer createBy;
    private LocalDateTime createTime;

    /**
     * 文件访问完整路径
     */
   // private String url;

    /**
     * 审核状态
     */
    private Integer auditStatus;

    /**
     * 审核意见
     */
    private String auditMind;



}
