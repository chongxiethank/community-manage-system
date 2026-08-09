package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.Activity;
import com.design.backend.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/activity")
public class ActivityController {

    @Autowired
    private ActivityService activityService;

    @GetMapping("/page")
    public Result<Page<Activity>> page(@RequestParam(defaultValue = "1") int pageNum,
                                       @RequestParam(defaultValue = "10") int pageSize,
                                       @RequestParam(required = false) String keyword) {
        return Result.success(activityService.page(pageNum, pageSize, keyword));
    }

    @GetMapping("/{id}")
    public Result<Activity> getById(@PathVariable Long id) {
        return Result.success(activityService.getById(id));
    }

    @PostMapping
    public Result<Activity> add(@RequestBody Activity activity) {
        return Result.success(activityService.add(activity));
    }

    @PutMapping
    public Result<Activity> update(@RequestBody Activity activity) {
        return Result.success(activityService.update(activity));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        activityService.delete(id);
        return Result.success();
    }
}