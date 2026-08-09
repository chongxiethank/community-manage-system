package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 社群帖子表
 * 对应表：community_post
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "community_post")
public class CommunityPost {

    /** 帖子ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 所属贴吧ID */
    private Long boardId;

    /** 发帖居民ID */
    private Long userId;

    /** 帖子标题 */
    @Column(length = 200)
    private String title;

    /** 帖子内容 */
    @Column(columnDefinition = "text")
    private String content;

    /** 图片（多个URL用逗号分隔） */
    @Column(length = 1000)
    private String images;

    /** 状态：0待审核 1已发布 2已驳回 3已删除 */
    private Integer status;

    /** 点赞数 */
    private Integer likes;

    /** 评论数 */
    private Integer comments;

    /** 浏览量 */
    private Integer views;

    /** 发布时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}