package com.hncu.onlineteach.mapper;

import com.hncu.onlineteach.pojo.dto.CoursePageQueryDTO;
import com.hncu.onlineteach.pojo.entity.Course;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hncu.onlineteach.pojo.vo.CourseDetailVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author luo
 * @since 2026-01-19
 */
@Mapper
public interface CourseMapper extends BaseMapper<Course> {

    CourseDetailVO selectCourseDetailById(Integer id);

    List<CourseDetailVO> pageQuery(String name, Integer typeId, long pageSize,long offset);

    long selectRecordTotal(CoursePageQueryDTO coursePageQueryDTO);

    List<CourseDetailVO> pageQueryByUserId(String name, Integer typeId,Integer userId, long pageSize,long offset);


    Integer countTotal(String name, Integer typeId, Integer userId, long pageSize, long offset);
}
