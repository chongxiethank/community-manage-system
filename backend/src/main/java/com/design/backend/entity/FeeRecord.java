package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 收费记录表
 * 对应表：fee_record
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "fee_record")
public class FeeRecord {

    /** 收费记录ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 缴费居民ID */
    private Long userId;

    /** 业务类型：活动费/场地租赁费 */
    @Column(length = 50)
    private String bizType;

    /** 关联业务ID（活动ID/预约ID） */
    private Long bizId;

    /** 收费金额（元） */
    @Column(precision = 10, scale = 2)
    private BigDecimal amount;

    /** 收取积分 */
    private Integer points;

    /** 支付方式：1现金 2积分 */
    private Integer payType;

    /** 状态：0未支付 1已支付 */
    private Integer status;

    /** 收费人（工作人员ID） */
    private Long createBy;

    /** 记录时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}