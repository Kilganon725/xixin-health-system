package com.xixin.health;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan;

@MapperScan("com.xixin.health.mapper")
@SpringBootApplication
public class XixinHealthApplication {

    public static void main(String[] args) {
        SpringApplication.run(XixinHealthApplication.class, args);
    }
}
