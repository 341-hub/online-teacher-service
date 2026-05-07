package com.hncu.onlineteach.service;

import com.hncu.onlineteach.pojo.dto.OrderDTO;
import com.hncu.onlineteach.pojo.dto.OrderModifyStatusDTO;
import com.hncu.onlineteach.pojo.dto.OrderPageQueryDTO;
import com.hncu.onlineteach.pojo.entity.Orders;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hncu.onlineteach.pojo.vo.OrderVO;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author luo
 * @since 2026-01-19
 */
public interface IOrdersService extends IService<Orders> {

    Result<Integer> saveOrder(OrderDTO orderDTO);

    PageResult<OrderVO> pageQuery(OrderPageQueryDTO pageQueryDTO);

    Result<Integer> updateStatus(OrderModifyStatusDTO modifyStatusDTO);

    Result<Orders> flushStatus(Integer id);
}
