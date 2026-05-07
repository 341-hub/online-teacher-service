package com.hncu.onlineteach.mapper;

import com.hncu.onlineteach.pojo.entity.ChooseCourse;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hncu.onlineteach.pojo.vo.ChooseCourseVO;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author luo
 * @since 2026-03-02
 */
public interface ChooseCourseMapper extends BaseMapper<ChooseCourse> {

    List<ChooseCourseVO> pageQuery(long offset, long pageSize, Integer courseId, Integer userId);
}
