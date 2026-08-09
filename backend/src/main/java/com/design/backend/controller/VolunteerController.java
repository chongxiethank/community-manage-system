package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.Volunteer;
import com.design.backend.service.VolunteerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/volunteer")
public class VolunteerController {

    @Autowired
    private VolunteerService volunteerService;

    @GetMapping("/page")
    public Result<Page<Volunteer>> page(@RequestParam(defaultValue = "1") int pageNum,
                                        @RequestParam(defaultValue = "10") int pageSize,
                                        @RequestParam(required = false) Integer status,
                                        @RequestParam(required = false) String keyword) {
        return Result.success(volunteerService.page(pageNum, pageSize, status, keyword));
    }

    @GetMapping("/{id}")
    public Result<Volunteer> getById(@PathVariable Long id) {
        return Result.success(volunteerService.getById(id));
    }

    @PostMapping
    public Result<Volunteer> add(@RequestBody Volunteer volunteer) {
        return Result.success(volunteerService.add(volunteer));
    }

    @PutMapping
    public Result<Volunteer> update(@RequestBody Volunteer volunteer) {
        return Result.success(volunteerService.update(volunteer));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        volunteerService.delete(id);
        return Result.success();
    }
}