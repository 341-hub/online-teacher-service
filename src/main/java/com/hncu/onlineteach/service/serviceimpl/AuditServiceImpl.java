package com.hncu.onlineteach.service.serviceimpl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hncu.onlineteach.pojo.dto.AuditDTO;
import com.hncu.onlineteach.pojo.dto.AuditStatusDTO;
import com.hncu.onlineteach.pojo.dto.AuditPageQueryDTO;
import com.hncu.onlineteach.pojo.entity.Audit;
import com.hncu.onlineteach.mapper.AuditMapper;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.IAuditService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hncu.onlineteach.tools.UserThreadLocal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author luo
 * @since 2026-01-21
 */
@Service
@Slf4j
public class AuditServiceImpl extends ServiceImpl<AuditMapper, Audit> implements IAuditService {

    @Override
    public Result<Integer> saveAudit(AuditDTO auditDTO) {
        Audit audit = BeanUtil.copyProperties(auditDTO, Audit.class);
        audit.setCreateTime(LocalDateTime.now());
        Integer id = UserThreadLocal.getUser().getId();
        audit.setCreateBy(id);

        boolean save = save(audit);
        if(save) {
            log.info("保存审核记录成功，id:{}",audit.getId());
            return Result.Success(audit.getId());
        }else{
            log.error("保存审核记录失败,audit:{}",audit);
            return Result.fail("保存审核记录失败");
        }

    }

    @Override
    public Result<Integer> updateStatus(AuditStatusDTO auditStatusDTO) {
        Audit audit = BeanUtil.copyProperties(auditStatusDTO, Audit.class);

//        audit.setUpdateTime(LocalDateTime.now());
//        LambdaUpdateWrapper<Audit> updateWrapper = new LambdaUpdateWrapper<>();
//
//        if()
        Integer id = UserThreadLocal.getUser().getId();
        audit.setAuditBy(id);
        boolean b = updateById(audit);
        if(b) {
            log.info("更新审核记录成功，id:{}",audit.getId());
            return Result.Success(audit.getId());
        }else{
            log.error("更新审核记录失败,audit:{}",audit);
            return Result.fail("保存审核记录失败");
        }
    }

    @Override
    public PageResult<Audit> pageQuery(AuditPageQueryDTO auditPageQueryDTO) {
        long pageIndex = auditPageQueryDTO.getPageIndex();
        long pageSize = auditPageQueryDTO.getPageSize();
        String courseName = auditPageQueryDTO.getCourseName();
        Integer status = auditPageQueryDTO.getStatus();

        Page<Audit> page = new Page<>(pageIndex,pageSize);

        LambdaQueryWrapper<Audit> queryWrapper = new LambdaQueryWrapper<Audit>()
                .like(StrUtil.isNotBlank(courseName), Audit::getCourseName, courseName)
                .eq(status != null &&status != 0, Audit::getStatus, status);

        page = page(page, queryWrapper);

        PageResult<Audit> pageResult = new PageResult<>(pageIndex,pageSize,page.getTotal(),page.getRecords());


        return pageResult;
    }
}
