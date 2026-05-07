package com.hncu.onlineteach.service.serviceimpl;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.fastjson.JSON;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.request.AlipayTradeQueryRequest;
import com.alipay.api.response.AlipayTradeQueryResponse;
import com.hncu.onlineteach.config.AlipayTemplate;
import com.hncu.onlineteach.mapper.ChooseCourseMapper;
import com.hncu.onlineteach.pojo.dto.OrderDTO;
import com.hncu.onlineteach.pojo.dto.OrderModifyStatusDTO;
import com.hncu.onlineteach.pojo.dto.OrderPageQueryDTO;
import com.hncu.onlineteach.pojo.entity.ChooseCourse;
import com.hncu.onlineteach.pojo.entity.Orders;
import com.hncu.onlineteach.mapper.OrdersMapper;
import com.hncu.onlineteach.pojo.vo.OrderVO;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.IOrdersService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
@RequiredArgsConstructor
public class OrdersServiceImpl extends ServiceImpl<OrdersMapper, Orders> implements IOrdersService {
    private final OrdersMapper ordersMapper;
    private final AlipayTemplate alipayTemplate;
    private final ChooseCourseMapper chooseCourseMapper;
    @Override
    public Result<Integer> saveOrder(OrderDTO orderDTO) {
        Orders orders = BeanUtil.copyProperties(orderDTO, Orders.class);

        orders.setStatus("WAIT_BUYER_PAY");
        orders.setCreateTime(LocalDateTime.now());

        boolean save = save(orders);
        Integer id = orders.getId();

        if(save) {
            log.info("保存订单成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("保存订单失败,orders:{}",orders);
            return Result.fail("保存订单失败");

        }
    }

    @Override
    public PageResult<OrderVO> pageQuery(OrderPageQueryDTO pageQueryDTO) {
        long pageIndex = pageQueryDTO.getPageIndex();

        long pageSize = pageQueryDTO.getPageSize();
        long offset = (pageIndex-1)* pageSize;

        Integer courseId = pageQueryDTO.getCourseId();

        Integer userId = pageQueryDTO.getUserId();

        List<OrderVO> list =  ordersMapper.pageQuery(offset,pageSize,courseId,userId);

        int total = ordersMapper.selectPageTotal(offset,pageSize,courseId,userId);


        return new PageResult<>(pageIndex,pageSize,total,list);
    }

    @Override
    public Result<Integer> updateStatus(OrderModifyStatusDTO modifyStatusDTO) {
        Orders orders = new Orders();
        orders.setId(modifyStatusDTO.getId());
        orders.setStatus(modifyStatusDTO.getStatus());

        boolean b = updateById(orders);


        if(b) {
            log.info("状态流转成功，id:{}",orders.getId());
            return Result.Success(orders.getId());
        }else{
            log.error("状态流转失败,id:{}",orders.getId());
            return Result.fail("状态流转失败");

        }
    }

    @Override
    public Result<Orders> flushStatus(Integer id) {
        Orders order = getById(id);
        Map<String, Object> map = null;
        if(order.getStatus().equals("WAIT_BUYER_PAY")){
            try {
                 map = queryAlipayOrder(order.getId().toString(), null);
            } catch (AlipayApiException e) {
                throw new RuntimeException(e);
            }
        }
        Orders newOder = new Orders();
        newOder.setId(order.getId());
        Object status = null;
        if (map != null) {
            status = map.get("tradeStatus");
        }
        if(status == null) return Result.Success(order);
        String statusStr = status.toString();

        newOder.setStatus(statusStr);

        updateById(newOder);
        order.setStatus(statusStr);

        if(statusStr.equals("TRADE_SUCCESS")){
            ChooseCourse chooseCourse = new ChooseCourse();
            chooseCourse.setUserId(order.getUserId());
            chooseCourse.setCourseId(order.getCourseId());
            chooseCourse.setCreateTime(LocalDateTime.now());
            chooseCourseMapper.insert(chooseCourse);
        }


        return Result.Success(order);
    }


    public Map<String, Object> queryAlipayOrder(
            String outTradeNo,
            String tradeNo) throws AlipayApiException {

        // 1. 从 AlipayTemplate 获取已经配置好的 AlipayClient
        //    注意：AlipayTemplate 中需要有 getAlipayClient() 方法返回客户端实例
        AlipayClient alipayClient = alipayTemplate.getAlipayClient();

        // 2. 创建交易查询请求对象
        AlipayTradeQueryRequest request = new AlipayTradeQueryRequest();

        // 3. 构造业务请求参数 (biz_content)
        //    out_trade_no 和 trade_no 至少传一个，如果都传，支付宝优先使用 trade_no [citation:2]
        Map<String, String> bizContent = new HashMap<>();
        if (outTradeNo != null) {
            bizContent.put("out_trade_no", outTradeNo);
        }
        if (tradeNo != null) {
            bizContent.put("trade_no", tradeNo);
        }
        request.setBizContent(JSON.toJSONString(bizContent));

        // 4. 执行查询请求，获取响应
        AlipayTradeQueryResponse response = alipayClient.execute(request);

        // 5. 处理响应结果
        Map<String, Object> result = new HashMap<>();
        if (response.isSuccess()) {
            // 调用成功，从 response 中获取订单状态等信息 [citation:2]
            log.info("查询支付宝订单成功，订单号: {}, 支付宝交易号: {}, 交易状态: {}",
                    response.getOutTradeNo(), response.getTradeNo(), response.getTradeStatus());

            result.put("code", "10000"); // 支付宝网关返回码，10000 表示成功
            result.put("msg", "Success");
            result.put("outTradeNo", response.getOutTradeNo());
            result.put("tradeNo", response.getTradeNo());
            result.put("tradeStatus", response.getTradeStatus()); // 核心状态：WAIT_BUYER_PAY, TRADE_SUCCESS 等 [citation:2]
            result.put("totalAmount", response.getTotalAmount());
            result.put("buyerId", response.getBuyerUserId());
            // ... 其他需要的字段
        } else {
            // 调用失败，可能是订单不存在或其他业务错误
            log.error("查询支付宝订单失败，错误码: {}, 错误描述: {}", response.getSubCode(), response.getSubMsg());
            result.put("code", response.getSubCode());
            result.put("msg", response.getSubMsg());
        }

        return result;
    }
}
