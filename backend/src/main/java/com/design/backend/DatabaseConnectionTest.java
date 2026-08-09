package com.design.backend;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * 数据库连接测试类
 * 用于验证 Spring Boot 能否成功连接 MySQL 数据库
 */
@SpringBootTest // 这是一个完整的 Spring Boot 测试注解
public class DatabaseConnectionTest {

    public static void main(String[] args) {
        System.out.println("=== 开始测试数据库连接 (无Web环境) ===");

        // 手动配置：只启动核心容器，不要启动 Tomcat (避免刚才的 Web 报错)
        ConfigurableApplicationContext context = new SpringApplicationBuilder(DatabaseConnectionTest.class)
                .web(WebApplicationType.NONE)
                .run(args);

        try {
            DataSource dataSource = context.getBean(DataSource.class);
            try (Connection connection = dataSource.getConnection()) {
                System.out.println("✅ 数据库连接成功！URL: " + connection.getMetaData().getURL());
                System.out.println("✅ 数据库用户名: " + connection.getMetaData().getUserName());
            }
        } catch (Exception e) {
            System.err.println("❌ 数据库连接失败！请检查账号密码和数据库服务！");
            e.printStackTrace();
        } finally {
            context.close();
            System.exit(0);
        }
    }
}