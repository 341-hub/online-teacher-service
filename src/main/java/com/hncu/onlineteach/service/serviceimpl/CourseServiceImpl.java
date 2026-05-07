package com.hncu.onlineteach.service.serviceimpl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.conditions.query.QueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hncu.onlineteach.mapper.CategoryMapper;
import com.hncu.onlineteach.pojo.dto.CourseDTO;
import com.hncu.onlineteach.pojo.dto.CourseModifyDTO;
import com.hncu.onlineteach.pojo.dto.CoursePageQueryDTO;
import com.hncu.onlineteach.pojo.entity.Category;
import com.hncu.onlineteach.pojo.entity.Course;
import com.hncu.onlineteach.mapper.CourseMapper;
import com.hncu.onlineteach.pojo.entity.Teachplan;
import com.hncu.onlineteach.pojo.vo.CourseDetailVO;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.ICourseService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hncu.onlineteach.service.ITeachplanService;
import com.hncu.onlineteach.tools.UserThreadLocal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author luo
 * @since 2026-01-19
 */
@Service
@RequiredArgsConstructor
public class CourseServiceImpl extends ServiceImpl<CourseMapper, Course> implements ICourseService {

    private final ITeachplanService teachplanService;
    private final CategoryMapper categoryMapper;
    private final CourseMapper courseMapper;

    /**
     * 分页查询
     *
     * @param coursePageQueryDTO 分页参数
     * @return 查询结果
     */
    @Override
    public PageResult<CourseDetailVO> pageQuery(CoursePageQueryDTO coursePageQueryDTO) {
        String name = coursePageQueryDTO.getName();
        Integer typeId = coursePageQueryDTO.getTypeId();
        long pageIndex = coursePageQueryDTO.getPageIndex();
        long pageSize = coursePageQueryDTO.getPageSize();
//
//        Page<Course> page = new Page<>(pageIndex, pageSize);
//
//        LambdaQueryWrapper<Course> queryWrapper = new LambdaQueryWrapper<Course>()
//                .like(StringUtils.isNotBlank(name), Course::getName, name)
//                .eq(typeId != null && typeId != 0, Course::getTypeId, typeId)
//                .eq(isfee!=null && isfee != 0, Course::getIsfee, isfee);
//
//        page = page(page, queryWrapper);

        List<CourseDetailVO> list = courseMapper.pageQuery(name,typeId,pageSize,(pageIndex-1)*pageSize);
        long total =  courseMapper.selectRecordTotal(coursePageQueryDTO);
        return new PageResult<>(pageIndex, pageSize,total,list);

    }

    @Override
    public Result<Integer> updateCourse(CourseModifyDTO courseModifyDTO) {
        if (courseModifyDTO.getId() == null) {
            return Result.fail("课程ID不能为空");
        }

        LambdaUpdateWrapper<Course> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(Course::getId, courseModifyDTO.getId());

        // 字符串字段：非空且非空白才更新
        if (StrUtil.isNotBlank(courseModifyDTO.getName())) {
            updateWrapper.set(Course::getName, courseModifyDTO.getName());
        }
        if (StrUtil.isNotBlank(courseModifyDTO.getImg())) {
            updateWrapper.set(Course::getImg, courseModifyDTO.getImg());
        }
        if (StrUtil.isNotBlank(courseModifyDTO.getDescription())) {
            updateWrapper.set(Course::getDescription, courseModifyDTO.getDescription());
        }

        if (StrUtil.isNotBlank(courseModifyDTO.getPhone())) {
            updateWrapper.set(Course::getPhone, courseModifyDTO.getPhone());
        }

        // 整数字段：非 null 且不等于 0 才更新
        if (courseModifyDTO.getTypeId() != null && courseModifyDTO.getTypeId() != 0) {
            updateWrapper.set(Course::getTypeId, courseModifyDTO.getTypeId());
        }
        if (courseModifyDTO.getIsfee() != null && courseModifyDTO.getIsfee() != 0) {
            updateWrapper.set(Course::getIsfee, courseModifyDTO.getIsfee());
        }
        if (courseModifyDTO.getStatus() != null && courseModifyDTO.getStatus() != 0) {
            updateWrapper.set(Course::getStatus, courseModifyDTO.getStatus());
        }


        // 金额字段（BigDecimal）：非 null 且大于 0 才更新
        if (courseModifyDTO.getPrice() != null && courseModifyDTO.getPrice().compareTo(BigDecimal.ZERO) > 0) {
            updateWrapper.set(Course::getPrice, courseModifyDTO.getPrice());
        }


        boolean success = update(updateWrapper);
        return success ? Result.Success("修改成功", courseModifyDTO.getId()) : Result.fail("修改失败");

    }

    @Override
    @Transactional
    public Result<Integer> saveCourse(CourseDTO courseDTO) {
        Course course = BeanUtil.copyProperties(courseDTO, Course.class);
        course.setStatus(1);
        course.setCreateTime(LocalDateTime.now());


//
        Integer userId = UserThreadLocal.getUser().getId();
        course.setCreateBy(userId);


        boolean save = save(course);

        // 添加课程计划中的根目录

        Teachplan teachplan = new Teachplan();
        teachplan.setCourseId(course.getId());
        teachplan.setDetail(course.getDescription());
        teachplan.setTitle(course.getName());
        teachplan.setCreateTime(LocalDateTime.now());
        teachplan.setParentId(0);

        teachplanService.save(teachplan);


        if (save) {
            return Result.Success("新增课程成功", course.getId());
        } else {
            return Result.fail("新增课程失败");
        }

    }

    @Override
    public Result<List<Course>> getByCategoryId(Integer categoryId) {

        List<Integer> list = categoryMapper.selectIdByParentId(categoryId);

        list.add(categoryId);

//        LambdaQueryWrapper<Course> in = new LambdaQueryWrapper<Course>().in(Course::getTypeId, list);
//
//        get

        List<Course> courseList = query().in("type_id", list).list();


        return Result.Success(courseList);
    }

    @Override
    public Result<CourseDetailVO> getCourseDetailById(Integer id) {
        CourseDetailVO courseDetailVO = courseMapper.selectCourseDetailById(id);
        return Result.Success(courseDetailVO);
    }

    @Override
    public PageResult<CourseDetailVO> pageQueryByUserId(CoursePageQueryDTO coursePageQueryDTO) {

        String name = coursePageQueryDTO.getName();
        Integer typeId = coursePageQueryDTO.getTypeId();
        Integer userId = UserThreadLocal.getUser().getId();
        long pageIndex = coursePageQueryDTO.getPageIndex();
        long pageSize = coursePageQueryDTO.getPageSize();
        long offset = (pageIndex-1)*pageSize;
        List<CourseDetailVO> list =  courseMapper.pageQueryByUserId(name,typeId,userId,pageSize,offset);

        Integer total =  courseMapper.countTotal(name,typeId,userId,pageSize,offset);
        return new PageResult<>(pageIndex,pageSize,total,list);
    }
}
