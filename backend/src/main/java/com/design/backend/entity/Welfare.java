package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 福利表
 * 对应表：welfare
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "welfare")
public class Welfare {

    /** 福利ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 福利名称（公益课名额/演出门票/节日礼品等） */
    @Column(length = 200)
    private String title;

    /** 福利图片 */
    @Column(length = 255)
    private String coverImage;

    /** 福利描述 */
    @Column(columnDefinition = "text")
    private String description;

    /** 发放总量 */
    private Integer totalCount;

    /** 剩余数量 */
    private Integer stock;

    /** 领取开始时间 */
    private LocalDateTime startTime;

    /** 领取结束时间 */
    private LocalDateTime endTime;

    /** 状态：1进行中 0已结束 */
    private Integer status;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}