package com.hncu.onlineteach.service.serviceimpl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hncu.onlineteach.mapper.CourseMapper;
import com.hncu.onlineteach.pojo.dto.ChooseCoursePageQueryDTO;
import com.hncu.onlineteach.pojo.dto.PageQuery;
import com.hncu.onlineteach.pojo.entity.ChooseCourse;
import com.hncu.onlineteach.mapper.ChooseCourseMapper;
import com.hncu.onlineteach.pojo.entity.Comments;
import com.hncu.onlineteach.pojo.entity.Course;
import com.hncu.onlineteach.pojo.entity.Users;
import com.hncu.onlineteach.pojo.vo.ChooseCourseVO;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.service.IChooseCourseService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hncu.onlineteach.tools.UserThreadLocal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author luo
 * @since 2026-03-02
 */
@Service
@RequiredArgsConstructor
public class ChooseCourseServiceImpl extends ServiceImpl<ChooseCourseMapper, ChooseCourse> implements IChooseCourseService {
    private final CourseMapper courseMapper;
    private final  ChooseCourseMapper chooseCourseMapper;
    @Override
    public PageResult<ChooseCourseVO> queryChooseCourse(ChooseCoursePageQueryDTO pageQuery) {
        long pageSize = pageQuery.getPageSize();
        long pageIndex = pageQuery.getPageIndex();
        Integer courseId = pageQuery.getCourseId();
        Integer userId = pageQuery.getUserId();
        long offset = (pageIndex-1) * pageSize;
        List<ChooseCourseVO> record = chooseCourseMapper.pageQuery(offset,pageSize,courseId,userId);

        // 创建查询条件来统计符合条件的总数
        LambdaQueryWrapper<ChooseCourse> countWrapper = new LambdaQueryWrapper<>();
        if (courseId != null && courseId != 0) {
            countWrapper.eq(ChooseCourse::getCourseId, courseId);
        }
        if (userId != null && userId != 0) {
            countWrapper.eq(ChooseCourse::getUserId, userId);
        }
        Long total = chooseCourseMapper.selectCount(countWrapper);

        return new PageResult<>(pageIndex, pageSize, total, record);


//
//        Page<ChooseCourse> chooseCoursePage = new Page<>(pageIndex, pageSize);
//
//        Users user = UserThreadLocal.getUser();
//        LambdaQueryWrapper<ChooseCourse> queryWrapper = new LambdaQueryWrapper<ChooseCourse>().eq(ChooseCourse::getUserId, user.getId());
//
//        Page<ChooseCourse> page = page(chooseCoursePage, queryWrapper);
//
//        List<Integer> courseIds = page.getRecords().stream().map(ChooseCourse::getCourseId).toList();
//        List<Course> courseList = courseMapper.selectByIds(courseIds);
//
//
//        return new PageResult<>(pageIndex,pageSize,page.getTotal(),courseList);
    }
}
