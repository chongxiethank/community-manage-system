package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.Notification;
import com.design.backend.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notification")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @GetMapping("/page")
    public Result<Page<Notification>> page(@RequestParam(defaultValue = "1") int pageNum,
                                           @RequestParam(defaultValue = "10") int pageSize,
                                           @RequestParam(required = false) Long userId,
                                           @RequestParam(required = false) Integer isRead,
                                           @RequestParam(required = false) String keyword) {
        return Result.success(notificationService.page(pageNum, pageSize, userId, isRead, keyword));
    }

    @GetMapping("/{id}")
    public Result<Notification> getById(@PathVariable Long id) {
        return Result.success(notificationService.getById(id));
    }

    @PostMapping
    public Result<Notification> add(@RequestBody Notification notification) {
        return Result.success(notificationService.add(notification));
    }

    @PutMapping
    public Result<Notification> update(@RequestBody Notification notification) {
        return Result.success(notificationService.update(notification));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        notificationService.delete(id);
        return Result.success();
    }
}