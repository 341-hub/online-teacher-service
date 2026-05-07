package com.hncu.onlineteach.service.serviceimpl;

import com.hncu.onlineteach.pojo.entity.RoleAuth;
import com.hncu.onlineteach.mapper.RoleAuthMapper;
import com.hncu.onlineteach.pojo.vo.RoleAuthVO;
import com.hncu.onlineteach.service.IRoleAuthService;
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
public class RoleAuthServiceImpl extends ServiceImpl<RoleAuthMapper, RoleAuth> implements IRoleAuthService {
    private final RoleAuthMapper roleAuthMapper;
    @Override
    public List<RoleAuthVO> getAll() {
        List<RoleAuthVO> list =   roleAuthMapper.selectAll();
        return list;
    }
}
