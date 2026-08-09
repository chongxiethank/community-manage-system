package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.VolunteerRecruit;
import com.design.backend.service.VolunteerRecruitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/volunteerRecruit")
public class VolunteerRecruitController {

    @Autowired
    private VolunteerRecruitService volunteerRecruitService;

    @GetMapping("/page")
    public Result<Page<VolunteerRecruit>> page(@RequestParam(defaultValue = "1") int pageNum,
                                               @RequestParam(defaultValue = "10") int pageSize,
                                               @RequestParam(required = false) Integer status,
                                               @RequestParam(required = false) String keyword) {
        return Result.success(volunteerRecruitService.page(pageNum, pageSize, status, keyword));
    }

    @GetMapping("/{id}")
    public Result<VolunteerRecruit> getById(@PathVariable Long id) {
        return Result.success(volunteerRecruitService.getById(id));
    }

    @PostMapping
    public Result<VolunteerRecruit> add(@RequestBody VolunteerRecruit recruit) {
        return Result.success(volunteerRecruitService.add(recruit));
    }

    @PutMapping
    public Result<VolunteerRecruit> update(@RequestBody VolunteerRecruit recruit) {
        return Result.success(volunteerRecruitService.update(recruit));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        volunteerRecruitService.delete(id);
        return Result.success();
    }
}