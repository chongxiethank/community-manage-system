package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 居民文化作品展示表
 * 对应表：artwork
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "artwork")
public class Artwork {

    /** 作品ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 作者（居民ID） */
    private Long userId;

    /** 作品标题 */
    @Column(length = 200)
    private String title;

    /** 作品类型：书画/摄影/手工制品 */
    @Column(length = 50)
    private String artworkType;

    /** 作品图片 */
    @Column(length = 500)
    private String imageUrl;

    /** 作品描述 */
    @Column(columnDefinition = "text")
    private String description;

    /** 状态：0待审核 1已展示 2已驳回 */
    private Integer status;

    /** 点赞数 */
    private Integer likes;

    /** 浏览量 */
    private Integer views;

    /** 审核人ID */
    private Long auditBy;

    /** 审核时间 */
    private LocalDateTime auditTime;

    /** 审核备注 */
    @Column(length = 255)
    private String auditRemark;

    /** 上传时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}