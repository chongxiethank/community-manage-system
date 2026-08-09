package com.design.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

// 重点：彻底排除掉所有数据库相关的自动配置
@SpringBootApplication
public class BackendApplication {

    public static void main(String[] args) {
        try {
            SpringApplication.run(BackendApplication.class, args);
            System.out.println("=== 项目启动成功！===");
        } catch (Exception e) {
            // 加上这个，如果启动失败，控制台一定会把真实错误红字打印出来
            e.printStackTrace();
        }
    }
}