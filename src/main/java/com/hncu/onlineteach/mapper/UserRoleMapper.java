package com.hncu.onlineteach.mapper;

import com.hncu.onlineteach.pojo.entity.Roles;
import com.hncu.onlineteach.pojo.entity.UserRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hncu.onlineteach.pojo.vo.UserRoleVO;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author luo
 * @since 2026-03-01
 */
public interface UserRoleMapper extends BaseMapper<UserRole> {

    List<UserRoleVO> selectAll();

    List<Roles> selectRoleByUserId(Integer userId);
}
