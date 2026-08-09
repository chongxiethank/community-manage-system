package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 活动签到核销表
 * 对应表：activity_sign_in
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "activity_sign_in")
public class ActivitySignIn {

    /** 签到ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 活动ID */
    private Long activityId;

    /** 报名记录ID */
    private Long registrationId;

    /** 签到居民ID */
    private Long userId;

    /** 核销码 */
    @Column(length = 20)
    private String signInCode;

    /** 签到时间 */
    private LocalDateTime signInTime;

    /** 核销人（工作人员ID） */
    private Long signInBy;

    /** 状态：0已作废 1有效 */
    private Integer status;

    /** 创建时间 */
    private LocalDateTime createTime;
}