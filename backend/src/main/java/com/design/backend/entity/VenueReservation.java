package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * 场地预约表
 * 对应表：venue_reservation
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "venue_reservation")
public class VenueReservation {

    /** 预约ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 场地ID */
    private Long venueId;

    /** 预约居民ID */
    private Long userId;

    /** 预约日期 */
    private LocalDate reserveDate;

    /** 开始时间 */
    private LocalTime startTime;

    /** 结束时间 */
    private LocalTime endTime;

    /** 预约用途（家庭聚会/社团活动/公益宣讲等） */
    @Column(length = 500)
    private String purpose;

    /** 状态：0待审核 1已通过 2已驳回 3已取消 4已完成 */
    private Integer status;

    /** 开门密码 */
    @Column(length = 50)
    private String accessCode;

    /** 场地使用核销码 */
    @Column(length = 20)
    private String verifyCode;

    /** 驳回原因 */
    @Column(length = 255)
    private String rejectReason;

    /** 费用（元） */
    @Column(precision = 10, scale = 2)
    private BigDecimal feeAmount;

    /** 逻辑删除：0未删除 1已删除 */
    private Integer deleted;

    /** 预约提交时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}