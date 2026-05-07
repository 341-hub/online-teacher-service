package com.hncu.onlineteach.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserPageQueryDTO extends PageQuery{
    /**
     * 用户名
     */
    private String username;

    /**
     * 昵称
     */
    private String nickname;

    private String email;
    private String phone;


    /**
     * 性别，1：男，2：女
     */
    private Integer sex;


    /**
     * 账号状态，1：启用，2：禁用
     */
    private Integer status;


}
