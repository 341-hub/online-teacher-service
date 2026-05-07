package com.hncu.onlineteach.service.serviceimpl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hncu.onlineteach.pojo.dto.*;
import com.hncu.onlineteach.pojo.entity.UserRole;
import com.hncu.onlineteach.pojo.entity.Users;
import com.hncu.onlineteach.mapper.UsersMapper;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.pojo.vo.UserVO;
import com.hncu.onlineteach.service.IUserRoleService;
import com.hncu.onlineteach.service.IUsersService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hncu.onlineteach.tools.UserThreadLocal;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author luo
 * @since 2026-01-19
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class UsersServiceImpl extends ServiceImpl<UsersMapper, Users> implements IUsersService {
    private  final IUserRoleService userRoleService;

    @Override
    public PageResult<Users> pageQuery(UserPageQueryDTO userPageQueryDTO) {
        long pageSize = userPageQueryDTO.getPageSize();
        long pageIndex = userPageQueryDTO.getPageIndex();

        String nickname = userPageQueryDTO.getNickname();
        Integer sex = userPageQueryDTO.getSex();
        String username = userPageQueryDTO.getUsername();
        String phone = userPageQueryDTO.getPhone();
        String email = userPageQueryDTO.getEmail();
        Integer status = userPageQueryDTO.getStatus();

        Page<Users> usersPage = new Page<>(pageIndex, pageSize);
        LambdaQueryWrapper<Users> queryWrapper = new LambdaQueryWrapper<Users>()
                .like(StrUtil.isNotBlank(nickname), Users::getNickname, nickname)
                .like(StrUtil.isNotBlank(username), Users::getUsername, username)
                .eq(sex!= null && sex != 0, Users::getSex, sex)
                .eq(status!= null && status!= 0, Users::getStatus, status)
                .eq(StrUtil.isNotBlank(email),Users::getEmail,email)
                .eq(StrUtil.isNotBlank(phone), Users::getPhone,phone);

        Page<Users> page = page(usersPage, queryWrapper);


        return new PageResult<Users>(pageIndex,pageSize,page.getTotal(),page.getRecords());
    }

    @Override
    public Result<Integer> updateUser(UserModifyDTO userModifyDTO) {

        Users users = BeanUtil.copyProperties(userModifyDTO, Users.class);

        if(userModifyDTO.getSex()==0 ) users.setSex(null);
        boolean b = updateById(users);

        if(b) {
            log.info("更新用户成功，id:{}",users.getId());
            return Result.Success(users.getId());
        }else{
            log.error("更新用户失败,users:{}",users);
            return Result.fail("更新用户失败");

        }
    }

    @Override
    @Transactional
    public Result<Integer> saveUser(UserDTO userDTO) {
        // 1. 基础非空与长度校验
        if (userDTO.getUsername() == null || userDTO.getUsername().trim().isEmpty()) {
            return Result.fail("用户名不能为空");
        }
        if (userDTO.getUsername().length() > 30) {
            return Result.fail("用户名长度不能超过30个字符");
        }

        if (userDTO.getPassword() == null || userDTO.getPassword().trim().isEmpty()) {
            return Result.fail("密码不能为空");
        }
        if (userDTO.getPassword().length() < 6 || userDTO.getPassword().length() > 16) {
            return Result.fail("密码长度必须在6~16位之间");
        }

        // 2. 可选字段长度与格式校验
        if (userDTO.getNickname() != null && userDTO.getNickname().length() > 30) {
            return Result.fail("昵称长度不能超过30个字符");
        }

        if (userDTO.getPhone() != null && !userDTO.getPhone().trim().isEmpty()) {
            String phoneRegex = "^1[3-9]\\d{9}$"; // 简单手机号正则
            if (!userDTO.getPhone().matches(phoneRegex)) {
                return Result.fail("手机号格式不正确");
            }
        }

        if (userDTO.getEmail() != null && !userDTO.getEmail().trim().isEmpty()) {
            String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
            if (!userDTO.getEmail().matches(emailRegex)) {
                return Result.fail("邮箱格式不正确");
            }
        }

        if (userDTO.getSex() != null && (userDTO.getSex() != 1 && userDTO.getSex() != 2)) {
            return Result.fail("性别只能为1（男）或2（女）");
        }

        // 3. 用户名唯一性校验（避免重复注册）
        long count = this.lambdaQuery().eq(Users::getUsername, userDTO.getUsername()).count();
        if (count > 0) {
            return Result.fail("用户名已存在");
        }

        // 4. 转换为实体并设置默认值
        Users user = BeanUtil.copyProperties(userDTO, Users.class);
        user.setStatus(1);                 // 默认启用
        user.setCreateTime(LocalDateTime.now());

        // 5. 保存用户
        boolean save = save(user);

        // 6.保存用户角色关联关系
        UserRole userRole = new UserRole();
        userRole.setUserId(user.getId());
        userRole.setRoleId(3);//普通用户

        boolean roleSave = userRoleService.save(userRole);


        if (save&&roleSave) {
            log.info("保存用户成功，id:{}", user.getId());
            return Result.Success(user.getId());
        } else {
            log.error("保存用户失败, users:{}", user);
            return Result.fail("保存用户失败");
        }
    }

    @Override
    public Result<Integer> updatePassword(UserModifyPasswordDTO passwordDTO) {

        Users users = BeanUtil.copyProperties(passwordDTO, Users.class);
        boolean b = updateById(users);
        if(b) {
            log.info("更新密码成功，id:{}",users.getId());
            return Result.Success(users.getId());
        }else{
            log.error("更新密码失败,id:{}",users.getId());
            return Result.fail("更新用户失败");

        }
    }

    @Override
    public Result<Integer> updateStatus(UserModifyStatusDTO modifyStatusDTO) {

        Users users = BeanUtil.copyProperties(modifyStatusDTO, Users.class);
        boolean b = updateById(users);
        if(b) {
            log.info("更新状态成功，id:{}",users.getId());
            return Result.Success(users.getId());
        }else{
            log.error("更新状态失败,id:{}",users.getId());
            return Result.fail("更新状态失败");

        }
    }


}
