package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.VolunteerService;
import com.design.backend.service.VolunteerServiceRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/volunteerService")
public class VolunteerServiceController {

    @Autowired
    private VolunteerServiceRecordService volunteerServiceRecordService;

    @GetMapping("/page")
    public Result<Page<VolunteerService>> page(@RequestParam(defaultValue = "1") int pageNum,
                                               @RequestParam(defaultValue = "10") int pageSize,
                                               @RequestParam(required = false) Long volunteerId,
                                               @RequestParam(required = false) Long userId,
                                               @RequestParam(required = false) Integer status) {
        return Result.success(volunteerServiceRecordService.page(pageNum, pageSize, volunteerId, userId, status));
    }

    @GetMapping("/{id}")
    public Result<VolunteerService> getById(@PathVariable Long id) {
        return Result.success(volunteerServiceRecordService.getById(id));
    }

    @PostMapping
    public Result<VolunteerService> add(@RequestBody VolunteerService service) {
        return Result.success(volunteerServiceRecordService.add(service));
    }

    @PutMapping
    public Result<VolunteerService> update(@RequestBody VolunteerService service) {
        return Result.success(volunteerServiceRecordService.update(service));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        volunteerServiceRecordService.delete(id);
        return Result.success();
    }
}