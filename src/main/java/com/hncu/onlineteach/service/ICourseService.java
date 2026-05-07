package com.hncu.onlineteach.service;

import com.hncu.onlineteach.pojo.dto.CourseDTO;
import com.hncu.onlineteach.pojo.dto.CourseModifyDTO;
import com.hncu.onlineteach.pojo.dto.CoursePageQueryDTO;
import com.hncu.onlineteach.pojo.entity.Course;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hncu.onlineteach.pojo.vo.CourseDetailVO;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author luo
 * @since 2026-01-19
 */
public interface ICourseService extends IService<Course> {

    /**
     * 分页查询
     * @param coursePageQueryDTO 分页参数
     * @return 查询结果
     */
    PageResult<CourseDetailVO> pageQuery(CoursePageQueryDTO coursePageQueryDTO);

    Result<Integer> updateCourse(CourseModifyDTO courseModifyDTO);

    Result<Integer> saveCourse(CourseDTO courseDTO);

    Result<List<Course>> getByCategoryId(Integer categoryId);

    Result<CourseDetailVO> getCourseDetailById(Integer id);

    PageResult<CourseDetailVO> pageQueryByUserId(CoursePageQueryDTO coursePageQueryDTO);
}
