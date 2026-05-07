package com.hncu.onlineteach.service;

import com.hncu.onlineteach.pojo.dto.RoleDTO;
import com.hncu.onlineteach.pojo.dto.RoleModifyDTO;
import com.hncu.onlineteach.pojo.entity.Roles;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hncu.onlineteach.pojo.vo.Result;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author luo
 * @since 2026-01-19
 */
public interface IRolesService extends IService<Roles> {

    Result<Integer> saveRole(RoleDTO roleDTO);

    Result<Integer> updateRole(RoleModifyDTO roleModifyDTO);
}
