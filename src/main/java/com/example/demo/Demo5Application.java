package com.example.demo; // 必须添加，和目录结构对应

import org.mybatis.spring.annotation.MapperScan; // 导入MapperScan注解
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.demo.mapper") // 扫描Mapper接口
public class Demo5Application {
    public static void main(String[] args) {
        // 类名必须和当前类名完全一致：Demo5Application
        SpringApplication.run(Demo5Application.class, args);
    }
}
