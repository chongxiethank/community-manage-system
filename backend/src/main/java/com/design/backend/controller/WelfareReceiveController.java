package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.WelfareReceive;
import com.design.backend.service.WelfareReceiveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/welfareReceive")
public class WelfareReceiveController {

    @Autowired
    private WelfareReceiveService welfareReceiveService;

    @GetMapping("/page")
    public Result<Page<WelfareReceive>> page(@RequestParam(defaultValue = "1") int pageNum,
                                             @RequestParam(defaultValue = "10") int pageSize,
                                             @RequestParam(required = false) Long welfareId,
                                             @RequestParam(required = false) Long userId,
                                             @RequestParam(required = false) Integer status,
                                             @RequestParam(required = false) String keyword) {
        return Result.success(welfareReceiveService.page(pageNum, pageSize, welfareId, userId, status, keyword));
    }

    @GetMapping("/{id}")
    public Result<WelfareReceive> getById(@PathVariable Long id) {
        return Result.success(welfareReceiveService.getById(id));
    }

    @PostMapping
    public Result<WelfareReceive> add(@RequestBody WelfareReceive receive) {
        return Result.success(welfareReceiveService.add(receive));
    }

    @PutMapping
    public Result<WelfareReceive> update(@RequestBody WelfareReceive receive) {
        return Result.success(welfareReceiveService.update(receive));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        welfareReceiveService.delete(id);
        return Result.success();
    }
}