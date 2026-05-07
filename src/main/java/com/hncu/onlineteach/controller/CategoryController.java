package com.hncu.onlineteach.controller;


import com.hncu.onlineteach.pojo.entity.Category;
import com.hncu.onlineteach.pojo.vo.CategoryVO;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.ICategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author luo
 * @since 2026-02-28
 */
@RestController
@RequestMapping("/category")
@Slf4j
@Tag(name = "课程分类管理")
@RequiredArgsConstructor
public class CategoryController {
    private final ICategoryService categoryService;


    @GetMapping("/query-all")
    @Operation(summary = "查询所有分类")
    public Result<CategoryVO> queryCategory() {
        return categoryService.getCategorys();

    }


    @PostMapping("/add")
    @Operation(summary = "添加分类")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer> addCategory(@RequestBody Category category) {
        return  categoryService.saveCategory(category);
    }

    @DeleteMapping("/remove/{id}")
    @Operation(summary = "删除分类")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer> removeCategory(@PathVariable Integer id) {
        boolean b = categoryService.RecursionRemoveById(id);
        if(b) {
            log.info("删除分类成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("删除分类失败,id:{}",id);
            return Result.fail("删除分类失败");
        }
    }


    @PutMapping("/modify")
    @Operation(summary = "更新分类")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer> modifyCategory(@RequestBody Category category) {


        boolean b = categoryService.updateById(category);
        Integer id = category.getId();
        if(b) {
            log.info("更新分类成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("更新分类失败,id:{}",id);
            return Result.fail("更新分类失败");
        }

    }

//
//    @GetMapping("/query-by-parentId")
//    @Operation(summary = "更加父id查询子分类")
//    public Result<List<Category>> queryByParentId ()

}
