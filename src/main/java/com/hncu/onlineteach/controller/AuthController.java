package com.hncu.onlineteach.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hncu.onlineteach.mapper.RolesMapper;
import com.hncu.onlineteach.mapper.UserRoleMapper;
import com.hncu.onlineteach.mapper.UsersMapper;
import com.hncu.onlineteach.pojo.dto.UserDTO;
import com.hncu.onlineteach.pojo.entity.Roles;
import com.hncu.onlineteach.pojo.entity.Users;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.IUserRoleService;
import com.hncu.onlineteach.service.IUsersService;
import com.hncu.onlineteach.tools.JwtUtils;
import com.hncu.onlineteach.tools.UserThreadLocal;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {


    private final AuthenticationManager authenticationManager;


    private final JwtUtils jwtUtils;


    private final IUsersService usersService;


    private final IUserRoleService userRoleService;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> loginRequest) {
        String username = loginRequest.get("username");
        String password = loginRequest.get("password");

        // 创建认证令牌
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(username, password);

        // 认证用户
        Authentication authentication = authenticationManager.authenticate(authenticationToken);

        // 设置认证信息到安全上下文
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 获取用户详情
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        // 从数据库中获取完整的用户信息
        Users user = usersService.getOne(new LambdaQueryWrapper<Users>()
                .eq(Users::getUsername, userDetails.getUsername()));
        List<Roles> role = userRoleService.getRolesByUserId(user.getId());


        // 存储用户信息到 ThreadLocal
        UserThreadLocal.setUser(user);

        // 生成 JWT 令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put("roles", userDetails.getAuthorities());
        String token = jwtUtils.generateToken(userDetails.getUsername(), claims);

        // 返回令牌
        Map<String, Object> response = new HashMap<>();
        response.put("token", token);
        user.setPassword(null);
        response.put("user", user);
        response.put("role",role);

        return response;
    }

    @PostMapping("/logout")
    public Map<String, Object> logout() {
        // 清除安全上下文
        SecurityContextHolder.clearContext();

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Logout successful");

        return response;
    }


    @PostMapping("/register")
    public Result<Integer> register(UserDTO userDTO) {

        Result<Integer> res = usersService.saveUser(userDTO);
        return res;

    }

}
