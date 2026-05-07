package com.hncu.onlineteach.controller;


import com.hncu.onlineteach.pojo.entity.RoleAuth;
import com.hncu.onlineteach.pojo.entity.UserRole;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.pojo.vo.RoleAuthVO;
import com.hncu.onlineteach.pojo.vo.UserRoleVO;
import com.hncu.onlineteach.service.IRoleAuthService;
import com.hncu.onlineteach.service.IUserRoleService;
import com.hncu.onlineteach.service.IUsersService;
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
@RequestMapping("/user-role")
@Slf4j
@RequiredArgsConstructor
public class UserRoleController {
    private final IUserRoleService userRoleService;

    @GetMapping("/query-all")
    @Operation(summary = "查询所有用户-角色关系")
    public Result<List<UserRoleVO>> queryAll(){
        List<UserRoleVO> list = userRoleService.getAll();
        return Result.Success(list);
    }

    @PostMapping("/add")
    @Operation(summary = "添加用户-角色关系")
    @PreAuthorize("hasAnyRole('admin','teach')")
    public Result<Integer> addRole(@RequestBody UserRole userRole){
        boolean save = userRoleService.save(userRole);
        Integer id = userRole.getId();
        if(save) {
            log.info("添加用户-角色关系成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("添加用户-角色关系失败,id:{}",id);
            return Result.fail("添加用户-角色关系失败");
        }

    }

    @PutMapping("/modify")
    @Operation(summary = "修改用户-角色关系关系")
    @PreAuthorize("hasAnyRole('admin','teach')")
    public Result<Integer> modifyRole(@RequestBody UserRole userRole) {
        boolean b = userRoleService.updateById(userRole);

        Integer id = userRole.getId();

        if(b) {
            log.info("修改用户-角色关系成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("修改用户-角色关系失败,id:{}",id);
            return Result.fail("修改用户-角色关系失败");
        }
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除用户-角色关系关系")
    @PreAuthorize("hasAnyRole('admin','teach')")
    public Result<Integer> removeROle(@PathVariable Integer id) {
        boolean b = userRoleService.removeById(id);

        if(b) {
            log.info("删除用户-角色关系成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("删除用户-角色关系失败,id:{}",id);
            return Result.fail("删除用户-角色关系失败");
        }
    }

}
