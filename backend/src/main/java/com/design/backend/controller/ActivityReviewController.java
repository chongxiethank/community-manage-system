package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.ActivityReview;
import com.design.backend.service.ActivityReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/activityReview")
public class ActivityReviewController {

    @Autowired
    private ActivityReviewService activityReviewService;

    @GetMapping("/page")
    public Result<Page<ActivityReview>> page(@RequestParam(defaultValue = "1") int pageNum,
                                             @RequestParam(defaultValue = "10") int pageSize,
                                             @RequestParam(required = false) Long activityId,
                                             @RequestParam(required = false) String keyword) {
        return Result.success(activityReviewService.page(pageNum, pageSize, activityId, keyword));
    }

    @GetMapping("/{id}")
    public Result<ActivityReview> getById(@PathVariable Long id) {
        return Result.success(activityReviewService.getById(id));
    }

    @PostMapping
    public Result<ActivityReview> add(@RequestBody ActivityReview review) {
        return Result.success(activityReviewService.add(review));
    }

    @PutMapping
    public Result<ActivityReview> update(@RequestBody ActivityReview review) {
        return Result.success(activityReviewService.update(review));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        activityReviewService.delete(id);
        return Result.success();
    }
}