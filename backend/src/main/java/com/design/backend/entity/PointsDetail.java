package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 积分流水明细表
 * 对应表：points_detail
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "points_detail")
public class PointsDetail {

    /** 明细ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 居民ID */
    private Long userId;

    /** 变动类型：1获得 2消耗 */
    private Integer changeType;

    /** 变动原因：活动签到/满意度评价/志愿者服务/积分兑换等 */
    @Column(length = 100)
    private String changeReason;

    /** 变动积分数（正数） */
    private Integer changePoints;

    /** 变动后积分余额 */
    private Integer balanceAfter;

    /** 关联业务类型（activity/venue/volunteer等） */
    @Column(length = 100)
    private String bizType;

    /** 关联业务ID */
    private Long bizId;

    /** 变动时间 */
    private LocalDateTime createTime;
}