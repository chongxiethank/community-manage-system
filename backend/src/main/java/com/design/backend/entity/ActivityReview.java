package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 活动回顾素材表
 * 对应表：activity_review
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "activity_review")
public class ActivityReview {

    /** 素材ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 活动ID */
    private Long activityId;

    /** 素材类型：1图片 2视频 */
    private Integer mediaType;

    /** 素材URL */
    @Column(length = 255)
    private String mediaUrl;

    /** 素材标题 */
    @Column(length = 200)
    private String title;

    /** 排序号 */
    private Integer sort;

    /** 创建时间 */
    private LocalDateTime createTime;
}