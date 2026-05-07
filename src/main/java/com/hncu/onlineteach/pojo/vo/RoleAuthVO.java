package com.hncu.onlineteach.pojo.vo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoleAuthVO {

    private Integer id;

    private Integer roleId;
    private String role;

    private Integer oauthId;
    private String oauth;
}
