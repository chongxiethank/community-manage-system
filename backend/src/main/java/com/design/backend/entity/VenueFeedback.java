package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 场地使用反馈表
 * 对应表：venue_feedback
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "venue_feedback")
public class VenueFeedback {

    /** 反馈ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 关联预约ID */
    private Long reservationId;

    /** 场地ID */
    private Long venueId;

    /** 反馈居民ID */
    private Long userId;

    /** 反馈类型：设备故障/卫生/其他 */
    @Column(length = 50)
    private String feedbackType;

    /** 反馈内容 */
    @Column(length = 1000)
    private String content;

    /** 反馈图片（多个URL用逗号分隔） */
    @Column(length = 1000)
    private String images;

    /** 状态：0待处理 1已处理 */
    private Integer status;

    /** 处理备注 */
    @Column(length = 500)
    private String handleRemark;

    /** 反馈时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}