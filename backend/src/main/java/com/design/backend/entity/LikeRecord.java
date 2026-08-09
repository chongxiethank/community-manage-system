package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 点赞记录表（帖子/作品/资讯通用）
 * 对应表：like_record
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "like_record")
public class LikeRecord {

    /** 点赞ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 点赞对象类型：post/artwork/news */
    @Column(length = 30)
    private String targetType;

    /** 点赞对象ID */
    private Long targetId;

    /** 点赞用户ID */
    private Long userId;

    /** 点赞时间 */
    private LocalDateTime createTime;
}