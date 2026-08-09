package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.LikeRecord;
import com.design.backend.service.LikeRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/likeRecord")
public class LikeRecordController {

    @Autowired
    private LikeRecordService likeRecordService;

    @GetMapping("/page")
    public Result<Page<LikeRecord>> page(@RequestParam(defaultValue = "1") int pageNum,
                                         @RequestParam(defaultValue = "10") int pageSize,
                                         @RequestParam(required = false) String targetType,
                                         @RequestParam(required = false) Long targetId,
                                         @RequestParam(required = false) Long userId) {
        return Result.success(likeRecordService.page(pageNum, pageSize, targetType, targetId, userId));
    }

    @GetMapping("/{id}")
    public Result<LikeRecord> getById(@PathVariable Long id) {
        return Result.success(likeRecordService.getById(id));
    }

    @PostMapping
    public Result<LikeRecord> add(@RequestBody LikeRecord likeRecord) {
        return Result.success(likeRecordService.add(likeRecord));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        likeRecordService.delete(id);
        return Result.success();
    }
}