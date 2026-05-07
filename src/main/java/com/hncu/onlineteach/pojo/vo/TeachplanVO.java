package com.hncu.onlineteach.pojo.vo;

import com.hncu.onlineteach.pojo.dto.TeachplanDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeachplanVO {
    private Integer id;

    /**
     * 课程计划标题
     */
    private String title;

    private String detail;

    /**
     * 父节点id
     */
    private Integer parentId;

    /**
     * 课程id
     */
    private Integer courseId;
    private Integer courseName;

    private String mediaId;

    private List<TeachplanVO> list;

}
