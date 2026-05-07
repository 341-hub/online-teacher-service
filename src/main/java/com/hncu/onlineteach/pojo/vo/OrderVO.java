package com.hncu.onlineteach.pojo.vo;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderVO {


    private Integer id;

    /**
     * 课程id
     */
    private Integer courseId;
    private String courseName;

    /**
     * 用户id
     */
    private Integer userId;
    private String username;

    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 支付方式
     */
    private String payType;

    /**
     * 订单状态
     */
    private String status;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

}
