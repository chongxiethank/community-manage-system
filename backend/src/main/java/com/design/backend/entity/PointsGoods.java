package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 积分商城商品表
 * 对应表：points_goods
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "points_goods")
public class PointsGoods {

    /** 商品ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 商品名称 */
    @Column(length = 100)
    private String name;

    /** 商品图片 */
    @Column(length = 255)
    private String coverImage;

    /** 兑换所需积分 */
    private Integer pointsPrice;

    /** 库存数量 */
    private Integer stock;

    /** 类型：1实物商品 2场地免费时长 */
    private Integer goodsType;

    /** 状态：1上架 0下架 */
    private Integer status;

    /** 商品描述 */
    @Column(length = 500)
    private String description;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}