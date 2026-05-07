package com.hncu.onlineteach.controller;


import com.hncu.onlineteach.pojo.entity.PlanMedia;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.IPlanMediaService;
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
@RequestMapping("/plan-media")
@Tag(name = "教学计划和媒体资源关联")
@RequiredArgsConstructor
@Slf4j
public class PlanMediaController {
    private final IPlanMediaService planMediaService;

    @PostMapping("/add")
    @PreAuthorize("hasAnyRole('admin','teach')")
    public Result<Integer> addPlanMedia(@RequestBody PlanMedia planMedia) {
        boolean save = planMediaService.save(planMedia);
        if (save) {
            return Result.Success("新增课程计划-媒体资源关系成功", planMedia.getId());
        } else {
            return Result.fail("新增课程计划-媒体资源关系失败");
        }
    }

    @DeleteMapping("/remove/{id}")
    @PreAuthorize("hasAnyRole('admin','teach')")
    public Result<Integer> removePlanMedia(@PathVariable Integer id) {
        boolean b = planMediaService.removeById(id);
        if(b) {
            log.info("删除课程计划-媒体资源关系成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("删除课程计划-媒体资源关系失败,id:{}",id);
            return Result.fail("删除课程计划-媒体资源关系失败");
        }
    }

}
