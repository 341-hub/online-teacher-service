package com.hncu.onlineteach.pojo.vo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRoleVO {

    private Integer id;

    private Integer userId;
    private String username;

    private Integer roleId;
    private String role;


}
