package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 志愿者服务时长记录表
 * 对应表：volunteer_service
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "volunteer_service")
public class VolunteerService {

    /** 服务记录ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 志愿者ID */
    private Long volunteerId;

    /** 志愿者用户ID */
    private Long userId;

    /** 关联活动ID */
    private Long activityId;

    /** 关联招募ID */
    private Long recruitId;

    /** 服务日期 */
    private LocalDate serviceDate;

    /** 服务时长（小时） */
    @Column(precision = 5, scale = 2)
    private BigDecimal serviceHours;

    /** 服务内容 */
    @Column(length = 500)
    private String content;

    /** 状态：0待确认 1已确认 */
    private Integer status;

    /** 证书状态：0未生成 1已生成 */
    private Integer certificateStatus;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}