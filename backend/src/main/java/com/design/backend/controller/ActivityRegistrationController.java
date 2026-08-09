package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.ActivityRegistration;
import com.design.backend.service.ActivityRegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/activityRegistration")
public class ActivityRegistrationController {

    @Autowired
    private ActivityRegistrationService activityRegistrationService;

    @GetMapping("/page")
    public Result<Page<ActivityRegistration>> page(@RequestParam(defaultValue = "1") int pageNum,
                                                   @RequestParam(defaultValue = "10") int pageSize,
                                                   @RequestParam(required = false) Long activityId,
                                                   @RequestParam(required = false) Integer status) {
        return Result.success(activityRegistrationService.page(pageNum, pageSize, activityId, status));
    }

    @GetMapping("/{id}")
    public Result<ActivityRegistration> getById(@PathVariable Long id) {
        return Result.success(activityRegistrationService.getById(id));
    }

    @PostMapping
    public Result<ActivityRegistration> add(@RequestBody ActivityRegistration registration) {
        return Result.success(activityRegistrationService.add(registration));
    }

    @PutMapping
    public Result<ActivityRegistration> update(@RequestBody ActivityRegistration registration) {
        return Result.success(activityRegistrationService.update(registration));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        activityRegistrationService.delete(id);
        return Result.success();
    }
}