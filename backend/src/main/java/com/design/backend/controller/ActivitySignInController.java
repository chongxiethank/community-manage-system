package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.ActivitySignIn;
import com.design.backend.service.ActivitySignInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/activitySignIn")
public class ActivitySignInController {

    @Autowired
    private ActivitySignInService activitySignInService;

    @GetMapping("/page")
    public Result<Page<ActivitySignIn>> page(@RequestParam(defaultValue = "1") int pageNum,
                                             @RequestParam(defaultValue = "10") int pageSize,
                                             @RequestParam(required = false) Long activityId,
                                             @RequestParam(required = false) String keyword) {
        return Result.success(activitySignInService.page(pageNum, pageSize, activityId, keyword));
    }

    @GetMapping("/{id}")
    public Result<ActivitySignIn> getById(@PathVariable Long id) {
        return Result.success(activitySignInService.getById(id));
    }

    @PostMapping
    public Result<ActivitySignIn> add(@RequestBody ActivitySignIn signIn) {
        return Result.success(activitySignInService.add(signIn));
    }

    @PutMapping
    public Result<ActivitySignIn> update(@RequestBody ActivitySignIn signIn) {
        return Result.success(activitySignInService.update(signIn));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        activitySignInService.delete(id);
        return Result.success();
    }
}