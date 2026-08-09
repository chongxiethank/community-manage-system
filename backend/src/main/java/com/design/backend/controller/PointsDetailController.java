package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.PointsDetail;
import com.design.backend.service.PointsDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pointsDetail")
public class PointsDetailController {

    @Autowired
    private PointsDetailService pointsDetailService;

    @GetMapping("/page")
    public Result<Page<PointsDetail>> page(@RequestParam(defaultValue = "1") int pageNum,
                                           @RequestParam(defaultValue = "10") int pageSize,
                                           @RequestParam(required = false) Long userId,
                                           @RequestParam(required = false) Integer changeType,
                                           @RequestParam(required = false) String keyword) {
        return Result.success(pointsDetailService.page(pageNum, pageSize, userId, changeType, keyword));
    }

    @GetMapping("/{id}")
    public Result<PointsDetail> getById(@PathVariable Long id) {
        return Result.success(pointsDetailService.getById(id));
    }

    @PostMapping
    public Result<PointsDetail> add(@RequestBody PointsDetail detail) {
        return Result.success(pointsDetailService.add(detail));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        pointsDetailService.delete(id);
        return Result.success();
    }
}