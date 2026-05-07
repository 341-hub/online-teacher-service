package com.hncu.onlineteach;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication
@EnableMethodSecurity
@MapperScan(value = "com.hncu.onlineteach.mapper")
public class OnlineTeachApplication {

    public static void main(String[] args) {
        SpringApplication.run(OnlineTeachApplication.class, args);
    }

}
