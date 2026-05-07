package com.hncu.onlineteach.pojo.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ChooseCoursePageQueryDTO extends PageQuery {
   private Integer courseId;
   private Integer userId;
}
