package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 活动表
 * 对应表：activity
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "activity")
public class Activity {

    /** 活动ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 活动主题 */
    @Column(length = 200)
    private String title;

    /** 活动分类：文化演出/公益讲座/手工体验/体育健身/亲子活动 */
    @Column(length = 50)
    private String category;

    /** 活动海报 */
    @Column(length = 255)
    private String coverImage;

    /** 活动介绍 */
    @Column(columnDefinition = "text")
    private String description;

    /** 活动地点 */
    @Column(length = 200)
    private String location;

    /** 关联场地ID */
    private Long venueId;

    /** 活动开始时间 */
    private LocalDateTime startTime;

    /** 活动结束时间 */
    private LocalDateTime endTime;

    /** 报名截止时间 */
    private LocalDateTime signupDeadline;

    /** 人数上限，0表示不限 */
    private Integer maxPeople;

    /** 参与人群：少儿/青年/老年/不限 */
    @Column(length = 50)
    private String targetAudience;

    /** 收费类型：0免费 1收费 */
    private Integer feeType;

    /** 收费标准（元） */
    @Column(precision = 10, scale = 2)
    private BigDecimal feeAmount;

    /** 活动流程 */
    @Column(columnDefinition = "text")
    private String flow;

    /** 讲师介绍 */
    @Column(length = 500)
    private String teacherInfo;

    /** 状态：0草稿 1待审核 2已发布 3进行中 4已结束 5已取消 */
    private Integer status;

    /** 创建人（工作人员ID） */
    private Long createBy;

    /** 逻辑删除：0未删除 1已删除 */
    private Integer deleted;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}