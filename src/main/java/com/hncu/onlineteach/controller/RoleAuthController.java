package com.hncu.onlineteach.controller;


import com.hncu.onlineteach.pojo.dto.RoleDTO;
import com.hncu.onlineteach.pojo.dto.RoleModifyDTO;
import com.hncu.onlineteach.pojo.entity.RoleAuth;
import com.hncu.onlineteach.pojo.entity.Roles;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.pojo.vo.RoleAuthVO;
import com.hncu.onlineteach.service.IRoleAuthService;
import com.hncu.onlineteach.service.IRolesService;
import io.swagger.v3.oas.annotations.Operation;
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
 * @since 2026-03-01
 */
@RestController
@RequestMapping("/role-auth")
@Slf4j
@RequiredArgsConstructor
public class RoleAuthController {
    private final IRoleAuthService roleAuthService;

    @GetMapping("/query-all")
    @Operation(summary = "查询所有角色-权限关系")
    public Result<List<RoleAuthVO>> queryAll(){
        List<RoleAuthVO> list = roleAuthService.getAll();
        return Result.Success(list);
    }

    @PostMapping("/add")
    @Operation(summary = "添加角色-权限关系")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer> addRole(@RequestBody RoleAuth roleAuth){
        boolean save = roleAuthService.save(roleAuth);
        Integer id = roleAuth.getId();
        if(save) {
            log.info("添加角色-权限关系成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("添加角色-权限关系失败,id:{}",id);
            return Result.fail("添加角色-权限关系失败");
        }

    }

    @PutMapping("/modify")
    @Operation(summary = "修改角色-权限关系")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer> modifyRole(@RequestBody RoleAuth roleAuth) {
        boolean b = roleAuthService.updateById(roleAuth);

        Integer id = roleAuth.getId();

        if(b) {
            log.info("修改角色-权限关系成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("修改角色-权限关系失败,id:{}",id);
            return Result.fail("修改角色-权限关系失败");
        }
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除角色-权限关系")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer> removeROle(@PathVariable Integer id) {
        boolean b = roleAuthService.removeById(id);

        if(b) {
            log.info("删除角色-权限关系成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("删除角色-权限关系失败,id:{}",id);
            return Result.fail("删除角色-权限关系失败");
        }
    }
}
