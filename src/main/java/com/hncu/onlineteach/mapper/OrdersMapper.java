package com.hncu.onlineteach.mapper;

import com.hncu.onlineteach.pojo.entity.Orders;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hncu.onlineteach.pojo.vo.OrderVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author luo
 * @since 2026-01-19
 */
@Mapper
public interface OrdersMapper extends BaseMapper<Orders> {

    List<OrderVO> pageQuery(long offset, long pageSize, Integer courseId, Integer userId);

    int selectPageTotal(long offset, long pageSize, Integer courseId, Integer userId);
}
