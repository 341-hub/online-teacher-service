package com.hncu.onlineteach.controller;


import cn.hutool.core.bean.BeanUtil;
import com.hncu.onlineteach.pojo.dto.*;
import com.hncu.onlineteach.pojo.entity.Users;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.pojo.vo.UserVO;
import com.hncu.onlineteach.service.IUsersService;
import com.hncu.onlineteach.tools.UserThreadLocal;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.User;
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
@RequestMapping("/users")
@Slf4j
@Tag(name = "用户管理")
@RequiredArgsConstructor
public class UsersController {
    private final IUsersService usersService;

    @PostMapping("/page-query")
    @Operation(summary = "分页查询用户信息")
    public PageResult<Users> pageQueryUsers(@RequestBody UserPageQueryDTO userPageQueryDTO) {
        return usersService.pageQuery(userPageQueryDTO);
    }

    @PutMapping("/modify")
    @Operation(summary = "根据id修改用户信息")
    public Result<Integer> modifyUser(@RequestBody UserModifyDTO userModifyDTO) {
      return   usersService.updateUser(userModifyDTO);
    }

    @PostMapping("/add")
    @Operation(summary = "添加用户")
    public Result<Integer> addUser(@RequestBody UserDTO userDTO) {
        return usersService.saveUser(userDTO);
    }

    @Operation(summary = "根据id删除用户")
    @DeleteMapping("/remove-by-id/{id}")
    public Result<Integer> removeUser( @PathVariable Integer id) {
        boolean b = usersService.removeById(id);

        if(b) {
            log.info("删除用户成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("删除用户失败,id:{}",id);
            return Result.fail("删除用户失败");
        }
    }

    @PutMapping("/modify/password")
    @Operation(summary = "根据id修改密码")
    public Result<Integer> modifyPassword(@RequestBody UserModifyPasswordDTO passwordDTO) {
        return usersService.updatePassword(passwordDTO);
    }

    @PutMapping("/modify/status")
    @Operation(summary = "修改账号状态")
    public Result<Integer> modifyStatus(@RequestBody UserModifyStatusDTO modifyStatusDTO) {
        return usersService.updateStatus(modifyStatusDTO);
    }


    @GetMapping("/query-detail")
    @Operation(summary = "获取已登录用户信息")
    public Result<UserVO> queryUserById() {
        Users user = UserThreadLocal.getUser();
        UserVO userVO = BeanUtil.copyProperties(user, UserVO.class);
        return Result.Success(userVO);
    }





}
