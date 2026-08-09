package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.SysRoleMenu;
import com.design.backend.service.SysRoleMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/sysRoleMenu")
public class SysRoleMenuController {

    @Autowired
    private SysRoleMenuService sysRoleMenuService;

    @GetMapping("/page")
    public Result<Page<SysRoleMenu>> page(@RequestParam(defaultValue = "1") int pageNum,
                                          @RequestParam(defaultValue = "10") int pageSize,
                                          @RequestParam(required = false) Long roleId) {
        return Result.success(sysRoleMenuService.page(pageNum, pageSize, roleId));
    }

    @GetMapping("/role/{roleId}")
    public Result<List<SysRoleMenu>> listByRoleId(@PathVariable Long roleId) {
        return Result.success(sysRoleMenuService.listByRoleId(roleId));
    }

    @GetMapping("/{id}")
    public Result<SysRoleMenu> getById(@PathVariable Long id) {
        return Result.success(sysRoleMenuService.getById(id));
    }

    @PostMapping
    public Result<SysRoleMenu> add(@RequestBody SysRoleMenu roleMenu) {
        return Result.success(sysRoleMenuService.add(roleMenu));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        sysRoleMenuService.delete(id);
        return Result.success();
    }

    /** 分配菜单：POST /sysRoleMenu/assign {"roleId":1,"menuIds":[1000,1001]} */
    @PostMapping("/assign")
    public Result<Void> assign(@RequestBody Map<String, Object> params) {
        Long roleId = Long.valueOf(params.get("roleId").toString());
        @SuppressWarnings("unchecked")
        List<Long> menuIds = (List<Long>) params.get("menuIds");
        sysRoleMenuService.assignMenus(roleId, menuIds);
        return Result.success();
    }
}