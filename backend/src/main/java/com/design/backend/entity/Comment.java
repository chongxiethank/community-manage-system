package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 评论表（帖子/作品/资讯通用）
 * 对应表：comment
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "comment")
public class Comment {

    /** 评论ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 评论对象类型：post帖子/artwork作品/news资讯 */
    @Column(length = 30)
    private String targetType;

    /** 评论对象ID */
    private Long targetId;

    /** 评论人ID */
    private Long userId;

    /** 父评论ID，0为顶级评论 */
    private Long parentId;

    /** 评论内容 */
    @Column(length = 1000)
    private String content;

    /** 状态：0待审核 1已通过 2已驳回 */
    private Integer status;

    /** 审核人ID */
    private Long auditBy;

    /** 审核时间 */
    private LocalDateTime auditTime;

    /** 评论时间 */
    private LocalDateTime createTime;
}