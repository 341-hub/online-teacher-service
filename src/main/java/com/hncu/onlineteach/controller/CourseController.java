package com.hncu.onlineteach.controller;


import cn.hutool.core.bean.BeanUtil;
import com.hncu.onlineteach.pojo.dto.CourseDTO;
import com.hncu.onlineteach.pojo.dto.CourseModifyDTO;
import com.hncu.onlineteach.pojo.dto.CoursePageQueryDTO;
import com.hncu.onlineteach.pojo.entity.Course;
import com.hncu.onlineteach.pojo.vo.CourseDetailVO;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.ICourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author luo
 * @since 2026-01-19
 */
@RestController
@RequestMapping("/course")
@RequiredArgsConstructor
@Tag(name = "课程管理")
public class CourseController {

    private final ICourseService courseService;

    /**
     * 分页查询
     * @param coursePageQueryDTO 分页参数
     * @return 查询结果
     */
    @PostMapping("/page-query")
    @Operation(summary = "课程分页查询",description = "分页查询课程信息")
    public PageResult<CourseDetailVO> pageQuery(@RequestBody CoursePageQueryDTO coursePageQueryDTO) {
     return courseService.pageQuery(coursePageQueryDTO);
    }

    @GetMapping("/query-by-id/{id}")
    @Operation(summary = "根据课程id查询课程详情")
    public Result<CourseDetailVO> queryCourse(@PathVariable Integer id) {
        return courseService.getCourseDetailById(id);

    }

    @GetMapping("/query-by-categoryId/{categoryId}")
    @Operation(summary = "根据分类id查找课程")
    public Result<List<Course>> queryByCategoryId(@PathVariable Integer categoryId) {
        return courseService.getByCategoryId(categoryId);

    }


    @PutMapping("/modify")
    @Operation(summary = "课程修改")
    @PreAuthorize("hasAnyRole('admin','teach')")
    public Result<Integer> alterCourse(@RequestBody CourseModifyDTO courseModifyDTO ) {
       return   courseService.updateCourse(courseModifyDTO);

    }


    @PostMapping("/add")
    @Operation(summary = "新增课程")
    @PreAuthorize("hasAnyRole('admin','teach')")
    public Result<Integer> addCourse(@RequestBody CourseDTO courseDTO) {
        return  courseService.saveCourse(courseDTO);
    }

    @DeleteMapping("/remove/{id}")
    @Operation(summary = "删除课程")
    @PreAuthorize("hasAnyRole('admin','teach')")
    public Result<Integer> removeById(@PathVariable Integer id) {
        boolean b = courseService.removeById(id);

        return Result.Success(id);
    }


    @PostMapping("/page-query/by-userId")
    @Operation(summary = "根据创建人分页查询课程",description = "根据创建人分页查询课程")
    public PageResult<CourseDetailVO> pageQueryByUserId(@RequestBody CoursePageQueryDTO coursePageQueryDTO) {
        return courseService.pageQueryByUserId(coursePageQueryDTO);
    }





}
