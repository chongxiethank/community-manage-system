package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 福利领取记录表
 * 对应表：welfare_receive
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "welfare_receive")
public class WelfareReceive {

    /** 领取记录ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 福利ID */
    private Long welfareId;

    /** 居民ID */
    private Long userId;

    /** 领取凭证码 */
    @Column(length = 20)
    private String receiveCode;

    /** 状态：0待领取 1已领取 */
    private Integer status;

    /** 领取时间 */
    private LocalDateTime receiveTime;

    /** 申请时间 */
    private LocalDateTime createTime;
}