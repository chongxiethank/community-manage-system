package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * 场地表
 * 对应表：venue
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "venue")
public class Venue {

    /** 场地ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 场地名称（如多功能厅、舞蹈室） */
    @Column(length = 100)
    private String name;

    /** 场地容量（人） */
    private Integer capacity;

    /** 配套设备（音响、投影、桌椅等） */
    @Column(length = 500)
    private String equipment;

    /** 开放开始时间 */
    private LocalTime openStartTime;

    /** 开放结束时间 */
    private LocalTime openEndTime;

    /** 状态：1正常 2维修 3暂停开放 */
    private Integer status;

    /** 预约规则说明 */
    @Column(length = 500)
    private String ruleDesc;

    /** 收费类型：0免费 1收费 */
    private Integer feeType;

    /** 收费标准（元/次或元/小时） */
    @Column(precision = 10, scale = 2)
    private BigDecimal feeAmount;

    /** 最长预约时长（小时） */
    private Integer maxDurationHours;

    /** 可提前预约天数 */
    private Integer advanceDays;

    /** 场地图片 */
    @Column(length = 255)
    private String coverImage;

    /** 场地介绍 */
    @Column(columnDefinition = "text")
    private String description;

    /** 逻辑删除：0未删除 1已删除 */
    private Integer deleted;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}