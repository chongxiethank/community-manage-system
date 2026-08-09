package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 积分账户表
 * 对应表：points_account
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "points_account")
public class PointsAccount {

    /** 账户ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 居民ID */
    private Long userId;

    /** 当前积分余额 */
    private Integer totalPoints;

    /** 累计获得积分 */
    private Integer totalEarned;

    /** 累计消耗积分 */
    private Integer totalSpent;

    /** 乐观锁版本号 */
    private Integer version;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}