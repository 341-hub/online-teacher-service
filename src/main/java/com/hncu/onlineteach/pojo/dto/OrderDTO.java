package com.hncu.onlineteach.pojo.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;



@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDTO {

    /**
     * 课程id
     */
    private Integer courseId;

    /**
     * 用户id
     */
    private Integer userId;

    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 支付方式
     */
    private String payType;

}
