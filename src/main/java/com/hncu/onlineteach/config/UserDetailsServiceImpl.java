package com.hncu.onlineteach.config;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hncu.onlineteach.mapper.*;
import com.hncu.onlineteach.pojo.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UsersMapper usersMapper;

    @Autowired
    private UserRoleMapper userRoleMapper;

    @Autowired
    private RolesMapper rolesMapper;

    @Autowired
    private RoleAuthMapper roleAuthMapper;

    @Autowired
    private OauthMapper oauthMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 从数据库中查询用户信息
        Users users = usersMapper.selectOne(new LambdaQueryWrapper<Users>()
                .eq(Users::getUsername, username));

        if (users == null) {
            throw new UsernameNotFoundException("用户不存在");
        }

        // 查询用户的角色
        List<UserRole> userRoles = userRoleMapper.selectList(new LambdaQueryWrapper<UserRole>()
                .eq(UserRole::getUserId, users.getId()));

        // 构建权限列表
        List<GrantedAuthority> authorities = new ArrayList<>();

        // 遍历用户的角色
        for (UserRole userRole : userRoles) {
            // 查询角色信息
            Roles role = rolesMapper.selectById(userRole.getRoleId());
            if (role != null) {
                // 添加角色权限
                authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getRole()));

                // 查询角色的权限
                List<RoleAuth> roleAuths = roleAuthMapper.selectList(new LambdaQueryWrapper<RoleAuth>()
                        .eq(RoleAuth::getRoleId, role.getId()));

                // 遍历角色的权限
                for (RoleAuth roleAuth : roleAuths) {
                    // 查询权限信息
                    Oauth oauth = oauthMapper.selectById(roleAuth.getOauthId());
                    if (oauth != null) {
                        // 添加权限
                        authorities.add(new SimpleGrantedAuthority(oauth.getAuth()));
                    }
                }
            }
        }

        // 构建 UserDetails 对象
        return User.withUsername(users.getUsername())
                .password(users.getPassword())
                .authorities(authorities)
                .build();
    }
}
