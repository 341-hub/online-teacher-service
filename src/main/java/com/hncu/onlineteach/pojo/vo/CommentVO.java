package com.hncu.onlineteach.pojo.vo;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CommentVO {

    /**
     * 评论id
     */
    private Integer id;

    /**
     * 用户id
     */
    private Integer userId;
    private String username;

    /**
     * 课程id
     */
    private Integer courseId;
    private String courseName;

    /**
     * 评论内容
     */
    private String content;

    private LocalDateTime createTime;
}
