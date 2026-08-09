package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.SysUserRole;
import com.design.backend.service.SysUserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/sysUserRole")
public class SysUserRoleController {

    @Autowired
    private SysUserRoleService sysUserRoleService;

    @GetMapping("/page")
    public Result<Page<SysUserRole>> page(@RequestParam(defaultValue = "1") int pageNum,
                                          @RequestParam(defaultValue = "10") int pageSize,
                                          @RequestParam(required = false) Long userId) {
        return Result.success(sysUserRoleService.page(pageNum, pageSize, userId));
    }

    @GetMapping("/user/{userId}")
    public Result<List<SysUserRole>> listByUserId(@PathVariable Long userId) {
        return Result.success(sysUserRoleService.listByUserId(userId));
    }

    @GetMapping("/{id}")
    public Result<SysUserRole> getById(@PathVariable Long id) {
        return Result.success(sysUserRoleService.getById(id));
    }

    @PostMapping
    public Result<SysUserRole> add(@RequestBody SysUserRole userRole) {
        return Result.success(sysUserRoleService.add(userRole));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        sysUserRoleService.delete(id);
        return Result.success();
    }

    /** 分配角色：POST /sysUserRole/assign {"userId":1,"roleIds":[1,2]} */
    @PostMapping("/assign")
    public Result<Void> assign(@RequestBody Map<String, Object> params) {
        Long userId = Long.valueOf(params.get("userId").toString());
        @SuppressWarnings("unchecked")
        List<Long> roleIds = (List<Long>) params.get("roleIds");
        sysUserRoleService.assignRoles(userId, roleIds);
        return Result.success();
    }
}