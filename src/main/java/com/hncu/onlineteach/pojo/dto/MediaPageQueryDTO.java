package com.hncu.onlineteach.pojo.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MediaPageQueryDTO extends PageQuery{

    /**
     * 文件名
     */
    private String filename;

    /**
     * 文件类型
     */
    private String fileType;


    /**
     * 审核状态
     */
    private Integer auditStatus;


}
