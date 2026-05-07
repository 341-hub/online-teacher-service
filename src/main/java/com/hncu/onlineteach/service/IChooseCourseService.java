package com.hncu.onlineteach.service;

import com.hncu.onlineteach.pojo.dto.ChooseCoursePageQueryDTO;
import com.hncu.onlineteach.pojo.dto.PageQuery;
import com.hncu.onlineteach.pojo.entity.ChooseCourse;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hncu.onlineteach.pojo.entity.Course;
import com.hncu.onlineteach.pojo.vo.ChooseCourseVO;
import com.hncu.onlineteach.pojo.vo.PageResult;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author luo
 * @since 2026-03-02
 */
public interface IChooseCourseService extends IService<ChooseCourse> {

    PageResult<ChooseCourseVO> queryChooseCourse(ChooseCoursePageQueryDTO pageQuery);
}
