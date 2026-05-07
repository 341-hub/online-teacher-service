package com.hncu.onlineteach.controller;


import com.hncu.onlineteach.pojo.dto.RoleDTO;
import com.hncu.onlineteach.pojo.dto.RoleModifyDTO;
import com.hncu.onlineteach.pojo.entity.Roles;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.IRolesService;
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
 * @since 2026-01-19
 */
@RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "角色管理")
public class RolesController {
    private final IRolesService rolesService;

    @GetMapping("/query-all")
    @Operation(summary = "查询所有角色")
    public Result<List<Roles>> queryAll(){
        List<Roles> list = rolesService.query().list();
        return Result.Success(list);
    }

    @PostMapping("/add")
    @Operation(summary = "添加角色")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer> addRole(@RequestBody RoleDTO roleDTO){
        return  rolesService.saveRole(roleDTO);
    }

    @PutMapping("/modify")
    @Operation(summary = "修改角色")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer> modifyRole(@RequestBody RoleModifyDTO roleModifyDTO) {
        return  rolesService.updateRole(roleModifyDTO);
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer> removeROle(@PathVariable Integer id) {
        boolean b = rolesService.removeById(id);

        if(b) {
            log.info("删除角色成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("删除角色失败,id:{}",id);
            return Result.fail("删除角色失败");
        }
    }

}
