package com.hncu.onlineteach.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserModifyPasswordDTO {

    private Integer id;
    private String password;
}
