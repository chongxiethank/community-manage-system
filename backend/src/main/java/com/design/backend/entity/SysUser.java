package com.design.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;//Lombok注解，自动生成getter/setter\toString等方法
import lombok.NoArgsConstructor;
import jakarta.persistence.*; //SpringBoot3.x
import java.time.LocalDateTime;
/*
系统用户实体类
 *sys_user
 *用途：存储所有登录用户（管理员等）的基本信息
 */
@Data                               // 自动生成所有getter/setter\toString 等方法
@NoArgsConstructor                  // 自动生成无参构造器（JPA 要求必须有无参构造）
@AllArgsConstructor                 // 自动生成包含所有字段的有参构造器（方便测试）
@Entity                             // 声明这是一个 JPA 实体类，会被扫描并映射到数据库表
@Table(name = "sys_user")           // 指定映射的表名（与数据库表名完全一致）
public class SysUser {
    @Id
    private Long id;                      // 主键ID
    @Column(length = 50)
    private String username;              // 用户名
    @JsonIgnore
    @Column(length = 100)
    private String password;              // 密码（加密存储）
    @Column(length = 50)
    private String realName;              // 真实姓名
    @Column(length = 20)
    private String phone;                 // 手机号
    @Column(length = 255)
    private String avatar;                // 头像URL
    private Integer gender;               // 性别（0-不限，1-男，2-女等）
    @Column(length = 20)
    private String ageGroup;              // 年龄段（如"18-25"）
    private Integer userType;             // 用户类型（1-居民，2-管理员，3-活动管理员等）
    private Integer status;               // 状态（0-禁用，1-启用）
    private Integer deleted;              // 逻辑删除（0-未删除，1-已删除）
    @Column(name = "create_time")
    private LocalDateTime createTime;     // 创建时间
    @Column(name = "update_time")
    private LocalDateTime updateTime;     // 更新时间

}