package com.hncu.onlineteach.service;

import com.hncu.onlineteach.pojo.entity.RoleAuth;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hncu.onlineteach.pojo.vo.RoleAuthVO;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author luo
 * @since 2026-03-01
 */
public interface IRoleAuthService extends IService<RoleAuth> {

    List<RoleAuthVO> getAll();
}
