package com.sixkery.basis.admin;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * @author sixkery
 */
@SpringBootApplication
@MapperScan("com.sixkery.basis.admin.mapper")
@ComponentScan(value = "com.sixkery.basis")

public class BasisApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(BasisApiApplication.class, args);
    }

}
