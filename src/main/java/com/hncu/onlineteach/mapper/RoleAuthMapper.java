package com.hncu.onlineteach.mapper;

import com.hncu.onlineteach.pojo.entity.RoleAuth;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hncu.onlineteach.pojo.vo.RoleAuthVO;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author luo
 * @since 2026-03-01
 */
public interface RoleAuthMapper extends BaseMapper<RoleAuth> {

    List<RoleAuthVO> selectAll();
}
