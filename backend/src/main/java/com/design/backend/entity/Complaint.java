package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 居民投诉表
 * 对应表：complaint
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "complaint")
public class Complaint {

    /** 投诉ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 投诉居民ID */
    private Long userId;

    /** 投诉标题 */
    @Column(length = 200)
    private String title;

    /** 投诉内容 */
    @Column(columnDefinition = "text")
    private String content;

    /** 投诉图片 */
    @Column(length = 1000)
    private String images;

    /** 投诉分类：设备/服务/活动/其他 */
    @Column(length = 50)
    private String category;

    /** 状态：0待处理 1处理中 2已处理 3已关闭 */
    private Integer status;

    /** 处理反馈内容 */
    @Column(length = 2000)
    private String replyContent;

    /** 处理人ID */
    private Long replyBy;

    /** 处理时间 */
    private LocalDateTime replyTime;

    /** 逻辑删除：0未删除 1已删除 */
    private Integer deleted;

    /** 投诉时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}