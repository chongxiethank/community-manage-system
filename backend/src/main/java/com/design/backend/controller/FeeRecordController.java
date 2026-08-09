package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.FeeRecord;
import com.design.backend.service.FeeRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/feeRecord")
public class FeeRecordController {

    @Autowired
    private FeeRecordService feeRecordService;

    @GetMapping("/page")
    public Result<Page<FeeRecord>> page(@RequestParam(defaultValue = "1") int pageNum,
                                        @RequestParam(defaultValue = "10") int pageSize,
                                        @RequestParam(required = false) Long userId,
                                        @RequestParam(required = false) Integer status) {
        return Result.success(feeRecordService.page(pageNum, pageSize, userId, status));
    }

    @GetMapping("/{id}")
    public Result<FeeRecord> getById(@PathVariable Long id) {
        return Result.success(feeRecordService.getById(id));
    }

    @PostMapping
    public Result<FeeRecord> add(@RequestBody FeeRecord feeRecord) {
        return Result.success(feeRecordService.add(feeRecord));
    }

    @PutMapping
    public Result<FeeRecord> update(@RequestBody FeeRecord feeRecord) {
        return Result.success(feeRecordService.update(feeRecord));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        feeRecordService.delete(id);
        return Result.success();
    }
}