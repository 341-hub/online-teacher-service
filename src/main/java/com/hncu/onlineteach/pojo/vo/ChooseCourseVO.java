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
public class ChooseCourseVO {

    private Integer id;

    private Integer courseId;
    private String courseName;
    private String courseImage;
    private String description;

    private Integer userId;
    private String username;

    private LocalDateTime createTime;
}
