package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 志愿者登记表
 * 对应表：volunteer
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "volunteer")
public class Volunteer {

    /** 志愿者ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 关联居民ID */
    private Long userId;

    /** 姓名 */
    @Column(length = 50)
    private String realName;

    /** 联系电话 */
    @Column(length = 20)
    private String phone;

    /** 擅长技能 */
    @Column(length = 500)
    private String skill;

    /** 累计服务时长（小时） */
    @Column(precision = 8, scale = 2)
    private BigDecimal totalHours;

    /** 状态：0审核中 1已登记 2已退出 */
    private Integer status;

    /** 登记时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}