package com.hncu.onlineteach.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.internal.util.AlipaySignature;
import com.alipay.api.request.AlipayTradeQueryRequest;
import com.alipay.api.response.AlipayTradeQueryResponse;
import com.hncu.onlineteach.config.AlipayTemplate;
import com.hncu.onlineteach.pojo.dto.OrderModifyStatusDTO;
import com.hncu.onlineteach.pojo.entity.ChooseCourse;
import com.hncu.onlineteach.pojo.entity.Orders;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.IChooseCourseService;
import com.hncu.onlineteach.service.IOrdersService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/alipay")
@Slf4j
@RequiredArgsConstructor
public class AliPayController {


    private final AlipayTemplate alipayTemplate;
    private final IOrdersService ordersService;
    private final IChooseCourseService chooseCourseService;

    @GetMapping(value = "/pay")
    public Result pay(@RequestParam Integer id) throws AlipayApiException {

        Orders order = ordersService.getById(id);
        return alipayTemplate.pay(order);
    }

    @PostMapping("/notify")
    public String payNotify(HttpServletRequest request) throws Exception {
        // 1. 获取支付宝异步通知的所有参数
        Map<String, String> params = new HashMap<>();
        Map<String, String[]> requestParams = request.getParameterMap();
        for (String name : requestParams.keySet()) {
            params.put(name, request.getParameter(name));
        }

        // 2. 获取关键参数（可根据需要打印日志）
        String tradeStatus = params.get("trade_status");
        String outTradeNo = params.get("out_trade_no");
        String totalAmount = params.get("total_amount");



        // 3. 验签（必须执行）
        boolean signVerified;
        try {
            signVerified = AlipaySignature.rsaCheckV1(
                    params,
                    alipayTemplate.getAlipayPublicKey(),
                    alipayTemplate.getCharset(),
                    alipayTemplate.getSignType()
            );
        } catch (AlipayApiException e) {
            // 验签异常，记录日志

            e.printStackTrace();
            return "failure";
        }

        if (!signVerified) {
            // 验签失败，可能被篡改，直接返回 failure
            return "failure";
        }

        // 4. 验签通过后，处理业务逻辑（注意幂等性）
        if ("TRADE_SUCCESS".equals(tradeStatus)) {
            System.out.println("=========支付宝异步回调验签成功========");
            System.out.println("商户订单号: " + outTradeNo);
            System.out.println("支付宝交易号: " + params.get("trade_no"));
            System.out.println("交易金额: " + totalAmount);
            System.out.println("买家付款时间: " + params.get("gmt_payment"));


            // 例如：orderService.updateStatus(outTradeNo, "PAID");
            ordersService.updateStatus(new OrderModifyStatusDTO(Integer.parseInt(outTradeNo),"TRADE_SUCCESS"));
            String courseIdStr = params.get("subject");   // 对应支付请求时的 courseId
            String userId = params.get("body");            // 对应支付请求时的 userId
            ChooseCourse chooseCourse = new ChooseCourse();
            chooseCourse.setCourseId(Integer.parseInt(courseIdStr));
            chooseCourse.setUserId(Integer.parseInt(userId));
            chooseCourseService.save(chooseCourse);


        }

        // 5. 必须返回 "success"（全小写），否则支付宝会重复通知
        return "success";
    }



}