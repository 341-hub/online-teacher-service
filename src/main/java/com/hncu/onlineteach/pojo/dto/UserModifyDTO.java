package com.hncu.onlineteach.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class UserModifyDTO {
    private Integer id;
    /**
     * 用户名
     */
    private String username;

    /**
     * 昵称
     */
    private String nickname;


    private String image;

    /**
     * 性别，1：男，2：女
     */
    private Integer sex;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 邮箱
     */
    private String email;

    private String password;
}
