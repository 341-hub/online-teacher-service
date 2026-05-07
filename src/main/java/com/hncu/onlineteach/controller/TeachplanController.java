package com.hncu.onlineteach.controller;


import com.hncu.onlineteach.pojo.dto.*;
import com.hncu.onlineteach.pojo.entity.Comments;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.pojo.vo.TeachplanVO;
import com.hncu.onlineteach.service.ICommentsService;
import com.hncu.onlineteach.service.ITeachplanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author luo
 * @since 2026-01-19
 */
@RestController
@RequestMapping("/teachplan")
@RequiredArgsConstructor
@Tag(name = "教学计划管理")
@Slf4j
public class TeachplanController {

    private final ITeachplanService teachplanService;
    @PostMapping("/add")
    @Operation(summary = "添加教学计划")
    @PreAuthorize("hasAnyRole('admin','teach')")
    public Result<Integer> addTeachplan(@RequestBody TeachplanDTO teachplanDTO) {
        return teachplanService.saveTeachplan(teachplanDTO);
    }

    @PostMapping("/query-by-courseId/{courseId}")
    @Operation(summary = "根据课程id查询教学计划")
    public Result<TeachplanVO> queryByCourseId (@PathVariable Integer courseId ) {
        return teachplanService.queryByCourseId(courseId);
    }

    @Operation(summary = "根据id删除教学计划")
    @DeleteMapping("/remove-by-id/{id}")
    @PreAuthorize("hasAnyRole('admin','teach')")
    public Result<Integer> removeTeachplan( @PathVariable Integer id) {
        boolean b = teachplanService.RecursionRemoveById(id);

        if(b) {
            log.info("删除教学计划成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("删除教学计划失败,id:{}",id);
            return Result.fail("删除教学计划失败");
        }
    }

    @Operation(summary = "修改教学计划")
    @PutMapping("/modify")
    @PreAuthorize("hasAnyRole('admin','teach')")
    public Result<Integer> modifyTeachplan(@RequestBody TeachplanModifyDTO teachplanModifyDTO) {
        return teachplanService.updateTeachplan(teachplanModifyDTO);
    }

}
