package com.hncu.onlineteach.service;

import com.hncu.onlineteach.pojo.dto.AuditDTO;
import com.hncu.onlineteach.pojo.dto.AuditStatusDTO;
import com.hncu.onlineteach.pojo.dto.AuditPageQueryDTO;
import com.hncu.onlineteach.pojo.entity.Audit;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author luo
 * @since 2026-01-21
 */
public interface IAuditService extends IService<Audit> {

    Result<Integer> saveAudit(AuditDTO auditDTO);

    Result<Integer> updateStatus(AuditStatusDTO auditStatusDTO);

    PageResult<Audit> pageQuery(AuditPageQueryDTO auditPageQueryDTO);
}
