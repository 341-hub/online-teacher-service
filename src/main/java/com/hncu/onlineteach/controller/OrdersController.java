package com.hncu.onlineteach.controller;


import com.hncu.onlineteach.pojo.dto.OrderDTO;
import com.hncu.onlineteach.pojo.dto.OrderModifyStatusDTO;
import com.hncu.onlineteach.pojo.dto.OrderPageQueryDTO;
import com.hncu.onlineteach.pojo.entity.Orders;
import com.hncu.onlineteach.pojo.vo.OrderVO;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.IOrdersService;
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
 * @since 2026-01-19
 */
@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
@Tag(name = "订单管理")
@Slf4j
public class OrdersController {
    private final IOrdersService ordersService;


    @PostMapping("/add")
    @Operation(summary = "创建订单")
    public Result<Integer> addOrder(@RequestBody OrderDTO orderDTO) {
       return  ordersService.saveOrder(orderDTO);
    }


    @PostMapping("/page-query")
    @Operation(summary = "分页查询订单列表")
    public PageResult<OrderVO> pageQuery(@RequestBody OrderPageQueryDTO pageQueryDTO) {
        return ordersService.pageQuery(pageQueryDTO);
    }

    @DeleteMapping("/remove/{id}")
    @PreAuthorize("hasRole('admin')")
    public Result<Integer> removeById(@PathVariable Integer id) {
        boolean b = ordersService.removeById(id);
        if(b) {
            log.info("删除订单成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("删除订单失败,id:{}",id);
            return Result.fail("删除权限失败");
        }
    }



    @PutMapping("/modify/status")
    public Result<Integer> ModifyStatus(@RequestBody OrderModifyStatusDTO modifyStatusDTO) {
        return ordersService.updateStatus(modifyStatusDTO);
    }

    @GetMapping("/flush/status/{id}")
    public Result<Orders>  flushStatus(@PathVariable Integer id) {
        return ordersService.flushStatus(id);
    }





}
