package com.hncu.onlineteach.controller;


import com.hncu.onlineteach.pojo.dto.AuditDTO;
import com.hncu.onlineteach.pojo.dto.AuditStatusDTO;
import com.hncu.onlineteach.pojo.dto.AuditPageQueryDTO;
import com.hncu.onlineteach.pojo.entity.Audit;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.IAuditService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author luo
 * @since 2026-01-21
 */
@RestController
@RequestMapping("/audit")
@Tag(name = "课程审核")
@RequiredArgsConstructor
@Slf4j
public class AuditController {
    private final IAuditService auditService;

    @PostMapping("/add")
    @Operation(summary = "添加审核记录")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer> addAudit(@RequestBody AuditDTO auditDTO) {
       return auditService.saveAudit(auditDTO);

    }

    @DeleteMapping("/remove/{id}")
    @Operation(summary = "根据id删除审核记录")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer> removeAudit(@PathVariable Integer id) {
        boolean b = auditService.removeById(id);
        if(b) {
            return Result.Success(id);
        }else {
            log.info("删除审核记录失败，审核记录id：{}",id);
            return Result.fail("删除失败");
        }
    }

    @PutMapping("/modify/status")
    @Operation(summary = "审核状态流转")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer> modifyAudit(@RequestBody AuditStatusDTO auditStatusDTO) {
        return auditService.updateStatus(auditStatusDTO);
    }

    @PostMapping("/page-query")
    @Operation(summary = "分页查询审核记录")
    @PreAuthorize("hasRole('admin')")
    public PageResult<Audit> pageQueryAudit(@RequestBody AuditPageQueryDTO auditPageQueryDTO){
        return auditService.pageQuery(auditPageQueryDTO);
    }



}
