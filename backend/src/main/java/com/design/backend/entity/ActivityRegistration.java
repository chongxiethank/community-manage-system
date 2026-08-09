package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 活动报名表
 * 对应表：activity_registration
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "activity_registration")
public class ActivityRegistration {

    /** 报名ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 活动ID */
    private Long activityId;

    /** 报名居民ID */
    private Long userId;

    /** 报名人数 */
    private Integer peopleCount;

    /** 特殊需求（如无障碍需求） */
    @Column(length = 500)
    private String specialNeed;

    /** 状态：0待审核 1已通过 2已驳回 3已取消 4已完成 */
    private Integer status;

    /** 审核人（工作人员ID） */
    private Long auditBy;

    /** 审核时间 */
    private LocalDateTime auditTime;

    /** 审核备注 */
    @Column(length = 255)
    private String auditRemark;

    /** 满意度评分（1-5） */
    private Integer satisfactionScore;

    /** 满意度评价内容 */
    @Column(length = 500)
    private String satisfactionComment;

    /** 逻辑删除：0未删除 1已删除 */
    private Integer deleted;

    /** 报名时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}