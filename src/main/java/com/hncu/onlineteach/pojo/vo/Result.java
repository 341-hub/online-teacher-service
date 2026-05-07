package com.hncu.onlineteach.pojo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {
    private Integer code;
    private String msg;
    private T data;


    public static<T>  Result<T> Success(String msg,  T data) {
        return new Result<T>(200,msg,data);
    }

    public static<T>  Result<T> Success( T data) {
        return new Result<T>(200,"",data);
    }

    public static<T> Result<T> fail(String msg) {
        return new Result<T>(500, msg,null);
    }
}