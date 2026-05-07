package com.hncu.onlineteach.controller;


import com.hncu.onlineteach.pojo.dto.RoleDTO;
import com.hncu.onlineteach.pojo.dto.RoleModifyDTO;
import com.hncu.onlineteach.pojo.entity.Oauth;
import com.hncu.onlineteach.pojo.entity.Roles;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.IOauthService;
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
@RequestMapping("/oauth")
@Slf4j
@Tag(name = "权限管理")
@RequiredArgsConstructor
public class OauthController {
    private final IOauthService oauthService;

    @GetMapping("/query-all")
    @Operation(summary = "查询所有权限")
    public Result<List<Oauth>> queryAll(){
        List<Oauth> list = oauthService.query().list();
        return Result.Success(list);
    }

    @PostMapping("/add")
    @Operation(summary = "添加权限")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer> addOauth(@RequestBody Oauth oauth){
        boolean save = oauthService.save(oauth);
        Integer id = oauth.getId();
        if(save) {
            log.info("保存权限成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("保存权限失败,id:{}",id);
            return Result.fail("保存权限失败");
        }
    }

    @PutMapping("/modify")
    @Operation(summary = "修改权限")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer> modifyOauth(@RequestBody Oauth oauth) {
        boolean b = oauthService.updateById(oauth);
        Integer id = oauth.getId();

        if(b) {
            log.info("删除权限成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("删除权限失败,id:{}",id);
            return Result.fail("删除权限失败");
        }
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "根据id删除权限")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer> removeOauth(@PathVariable Integer id) {
        boolean b = oauthService.removeById(id);

        if(b) {
            log.info("删除权限成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("删除权限失败,id:{}",id);
            return Result.fail("删除权限失败");
        }
    }

}
