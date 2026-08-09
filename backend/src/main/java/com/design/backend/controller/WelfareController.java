package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.Welfare;
import com.design.backend.service.WelfareService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/welfare")
public class WelfareController {

    @Autowired
    private WelfareService welfareService;

    @GetMapping("/page")
    public Result<Page<Welfare>> page(@RequestParam(defaultValue = "1") int pageNum,
                                      @RequestParam(defaultValue = "10") int pageSize,
                                      @RequestParam(required = false) Integer status,
                                      @RequestParam(required = false) String keyword) {
        return Result.success(welfareService.page(pageNum, pageSize, status, keyword));
    }

    @GetMapping("/{id}")
    public Result<Welfare> getById(@PathVariable Long id) {
        return Result.success(welfareService.getById(id));
    }

    @PostMapping
    public Result<Welfare> add(@RequestBody Welfare welfare) {
        return Result.success(welfareService.add(welfare));
    }

    @PutMapping
    public Result<Welfare> update(@RequestBody Welfare welfare) {
        return Result.success(welfareService.update(welfare));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        welfareService.delete(id);
        return Result.success();
    }
}