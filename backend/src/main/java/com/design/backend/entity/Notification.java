package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 系统通知表
 * 对应表：notification
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "notification")
public class Notification {

    /** 通知ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 接收用户ID，0表示全体公告 */
    private Long userId;

    /** 通知标题 */
    @Column(length = 200)
    private String title;

    /** 通知内容 */
    @Column(length = 2000)
    private String content;

    /** 类型：活动提醒/审核结果/系统公告 */
    @Column(length = 50)
    private String notifyType;

    /** 关联业务类型 */
    @Column(length = 50)
    private String bizType;

    /** 关联业务ID */
    private Long bizId;

    /** 是否已读：0未读 1已读 */
    private Integer isRead;

    /** 发送时间 */
    private LocalDateTime createTime;
}