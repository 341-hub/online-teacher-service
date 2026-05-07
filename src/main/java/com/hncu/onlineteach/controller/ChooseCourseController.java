package com.hncu.onlineteach.controller;


import com.hncu.onlineteach.pojo.dto.ChooseCoursePageQueryDTO;
import com.hncu.onlineteach.pojo.dto.PageQuery;
import com.hncu.onlineteach.pojo.entity.ChooseCourse;
import com.hncu.onlineteach.pojo.entity.Course;
import com.hncu.onlineteach.pojo.entity.Users;
import com.hncu.onlineteach.pojo.vo.ChooseCourseVO;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.IChooseCourseService;
import com.hncu.onlineteach.tools.UserThreadLocal;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author luo
 * @since 2026-03-02
 */
@RestController
@RequestMapping("/choose-course")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "选课管理")
public class ChooseCourseController {
    private final IChooseCourseService chooseCourseService;


    @PostMapping("/page-query-choose")
    public PageResult<ChooseCourseVO> queryChooseCourse(@RequestBody ChooseCoursePageQueryDTO pageQuery) {
        return chooseCourseService.queryChooseCourse(pageQuery);
    }


    @PostMapping("/add")
    public Result<Integer> addChooseCourse(@RequestBody ChooseCourse chooseCourse) {

        if(chooseCourse.getUserId() == null || chooseCourse.getUserId() == 0) {
            Users user = UserThreadLocal.getUser();
            chooseCourse.setUserId(user.getId());
        }

        chooseCourse.setCreateTime(LocalDateTime.now());
        boolean save = chooseCourseService.save(chooseCourse);
        Integer id  = chooseCourse.getId();
        if(save) {
            log.info("保存选课记录成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("保存选课记录失败,id:{}",id);
            return Result.fail("删除选课记录失败");
        }
    }


    @PutMapping("/modify")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer>modifyChooseCourse(@RequestBody ChooseCourse chooseCourse) {
        boolean b = chooseCourseService.updateById(chooseCourse);
        Integer id =  chooseCourse.getId();
        if(b) {
            log.info("修改选课记录成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("修改选课记录失败,id:{}",id);
            return Result.fail("删除选课记录失败");
        }
    }

    @DeleteMapping("/remove/{id}")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer> removeChooseCourse(@PathVariable Integer id) {
        boolean b = chooseCourseService.removeById(id);
        if(b) {
            log.info("删除选课记录成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("删除选课记录失败,id:{}",id);
            return Result.fail("删除选课记录失败");
        }
    }

    @GetMapping("/query/user-course")
    public Result<Boolean> queryUserCourse(Integer userId, Integer courseId) {

        ChooseCourse chooseCourse = chooseCourseService.query().eq("user_id", userId).eq("course_id", courseId).one();
        if(chooseCourse == null) {
            return Result.Success(false);
        }else {
            return Result.Success(true);
        }


    }

}
