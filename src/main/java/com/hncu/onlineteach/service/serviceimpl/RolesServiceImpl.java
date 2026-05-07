package com.hncu.onlineteach.service.serviceimpl;

import cn.hutool.core.bean.BeanUtil;
import com.hncu.onlineteach.pojo.dto.RoleDTO;
import com.hncu.onlineteach.pojo.dto.RoleModifyDTO;
import com.hncu.onlineteach.pojo.entity.Roles;
import com.hncu.onlineteach.mapper.RolesMapper;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.IRolesService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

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
public class RolesServiceImpl extends ServiceImpl<RolesMapper, Roles> implements IRolesService {

    @Override
    public Result<Integer> saveRole(RoleDTO roleDTO) {
        Roles roles = BeanUtil.copyProperties(roleDTO, Roles.class);
        boolean save = save(roles);
        Integer id = roles.getId();

        if(save) {
            log.info("保存角色成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("保存角色失败,id:{}",id);
            return Result.fail("保存角色失败");
        }
    }

    @Override
    public Result<Integer> updateRole(RoleModifyDTO roleModifyDTO) {
        Roles roles = BeanUtil.copyProperties(roleModifyDTO, Roles.class);
        boolean b = updateById(roles);
        Integer id = roles.getId();

        if(b) {
            log.info("修改角色成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("修改角色失败,id:{}",id);
            return Result.fail("修改角色失败");
        }
    }
}
