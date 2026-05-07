package com.hncu.onlineteach.pojo.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MediaModifyDTO {
    /**
     * 文件的md5值
     */

    private String id;

    /**
     * 文件名
     */
    private String filename;

//    /**
//     * 文件类型
//     */
//    private String fileType;
//
//    /**
//     * 文件存储的桶
//     */
//    private String bucket;
//
//    /**
//     * 文件存储的路径
//     */
//    private String filePath;
//
//    /**
//     * 文件大小
//     */
//    private Long fileSize;

    /**
     * 审核状态
     */
    private Integer auditStatus;

    /**
     * 审核意见
     */
    private String auditMind;

}
