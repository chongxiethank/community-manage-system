package com.design.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 菜单权限表
 * 对应表：sys_menu
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "sys_menu")
public class SysMenu {

    /** 菜单ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 父菜单ID，0为顶级 */
    private Long parentId;

    /** 菜单名称 */
    @Column(length = 50)
    private String menuName;

    /** 类型：1目录 2菜单 3按钮 */
    private Integer menuType;

    /** 前端路由路径 */
    @Column(length = 200)
    private String path;

    /** 前端组件路径 */
    @Column(length = 200)
    private String component;

    /** 权限标识，如 activity:audit */
    @Column(length = 200)
    private String perms;

    /** 菜单图标 */
    @Column(length = 100)
    private String icon;

    /** 排序号 */
    private Integer sort;

    /** 状态：0禁用 1正常 */
    private Integer status;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}