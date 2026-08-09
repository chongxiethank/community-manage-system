package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 文化资讯表
 * 对应表：news
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "news")
public class News {

    /** 资讯ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 标题 */
    @Column(length = 200)
    private String title;

    /** 封面图 */
    @Column(length = 255)
    private String coverImage;

    /** 正文内容（图文） */
    @Column(columnDefinition = "mediumtext")
    private String content;

    /** 视频URL */
    @Column(length = 255)
    private String mediaUrl;

    /** 类型：活动回顾/政策通知/文化科普 */
    @Column(length = 50)
    private String newsType;

    /** 作者 */
    @Column(length = 50)
    private String author;

    /** 浏览量 */
    private Integer views;

    /** 状态：0草稿 1已发布 */
    private Integer status;

    /** 发布人ID */
    private Long createBy;

    /** 发布时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}