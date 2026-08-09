package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 积分兑换记录表
 * 对应表：points_exchange
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "points_exchange")
public class PointsExchange {

    /** 兑换记录ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 居民ID */
    private Long userId;

    /** 商品ID */
    private Long goodsId;

    /** 消耗积分数 */
    private Integer pointsCost;

    /** 兑换数量 */
    private Integer quantity;

    /** 兑换核销码 */
    @Column(length = 20)
    private String exchangeCode;

    /** 状态：0待领取 1已领取 2已取消 */
    private Integer status;

    /** 领取时间 */
    private LocalDateTime receiveTime;

    /** 兑换时间 */
    private LocalDateTime createTime;
}