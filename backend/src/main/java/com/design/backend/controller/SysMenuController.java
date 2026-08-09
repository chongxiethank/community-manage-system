package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.SysMenu;
import com.design.backend.service.SysMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sysMenu")
public class SysMenuController {

    @Autowired
    private SysMenuService sysMenuService;

    @GetMapping("/page")
    public Result<Page<SysMenu>> page(@RequestParam(defaultValue = "1") int pageNum,
                                      @RequestParam(defaultValue = "10") int pageSize,
                                      @RequestParam(required = false) String keyword) {
        return Result.success(sysMenuService.page(pageNum, pageSize, keyword));
    }

    @GetMapping("/list")
    public Result<List<SysMenu>> list() {
        return Result.success(sysMenuService.listAll());
    }

    @GetMapping("/{id}")
    public Result<SysMenu> getById(@PathVariable Long id) {
        return Result.success(sysMenuService.getById(id));
    }

    @PostMapping
    public Result<SysMenu> add(@RequestBody SysMenu menu) {
        return Result.success(sysMenuService.add(menu));
    }

    @PutMapping
    public Result<SysMenu> update(@RequestBody SysMenu menu) {
        return Result.success(sysMenuService.update(menu));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        sysMenuService.delete(id);
        return Result.success();
    }
}