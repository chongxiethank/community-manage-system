package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 志愿者招募表
 * 对应表：volunteer_recruit
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "volunteer_recruit")
public class VolunteerRecruit {

    /** 招募ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 招募标题 */
    @Column(length = 200)
    private String title;

    /** 招募详情 */
    @Column(columnDefinition = "text")
    private String content;

    /** 类型：活动协助/日常运营 */
    @Column(length = 50)
    private String recruitType;

    /** 招募人数 */
    private Integer needCount;

    /** 报名截止时间 */
    private LocalDateTime signupDeadline;

    /** 状态：0招募中 1已结束 */
    private Integer status;

    /** 发布人ID */
    private Long createBy;

    /** 发布时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}