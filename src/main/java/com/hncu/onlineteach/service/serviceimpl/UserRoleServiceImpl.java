package com.hncu.onlineteach.service.serviceimpl;

import com.hncu.onlineteach.pojo.entity.Roles;
import com.hncu.onlineteach.pojo.entity.UserRole;
import com.hncu.onlineteach.mapper.UserRoleMapper;
import com.hncu.onlineteach.pojo.vo.UserRoleVO;
import com.hncu.onlineteach.service.IUserRoleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author luo
 * @since 2026-03-01
 */
@Service
@RequiredArgsConstructor
public class UserRoleServiceImpl extends ServiceImpl<UserRoleMapper, UserRole> implements IUserRoleService {
    private final UserRoleMapper userRoleMapper;
    @Override
    public List<UserRoleVO> getAll() {
        List<UserRoleVO> list = userRoleMapper.selectAll();
        return list;
    }

    public List<Roles> getRolesByUserId(Integer id){
        List<Roles> roles = userRoleMapper.selectRoleByUserId(id);
        return roles;
    }
}
