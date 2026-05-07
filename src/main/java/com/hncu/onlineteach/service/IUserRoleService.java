package com.hncu.onlineteach.service;

import com.hncu.onlineteach.pojo.entity.Roles;
import com.hncu.onlineteach.pojo.entity.UserRole;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hncu.onlineteach.pojo.vo.UserRoleVO;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author luo
 * @since 2026-03-01
 */
public interface IUserRoleService extends IService<UserRole> {

    List<UserRoleVO> getAll();

    List<Roles> getRolesByUserId(Integer id);
}
