package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 社区社群贴吧表
 * 对应表：community_board
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "community_board")
public class CommunityBoard {

    /** 贴吧ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 贴吧名称（书画社/舞蹈社/读书社/健身社等） */
    @Column(length = 100)
    private String name;

    /** 图标 */
    @Column(length = 255)
    private String icon;

    /** 简介 */
    @Column(length = 500)
    private String description;

    /** 兴趣分类 */
    @Column(length = 50)
    private String category;

    /** 状态：1启用 0停用 */
    private Integer status;

    /** 创建人ID */
    private Long createBy;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}