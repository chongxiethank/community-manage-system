package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.Complaint;
import com.design.backend.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/complaint")
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    @GetMapping("/page")
    public Result<Page<Complaint>> page(@RequestParam(defaultValue = "1") int pageNum,
                                        @RequestParam(defaultValue = "10") int pageSize,
                                        @RequestParam(required = false) Integer status,
                                        @RequestParam(required = false) String keyword) {
        return Result.success(complaintService.page(pageNum, pageSize, status, keyword));
    }

    @GetMapping("/{id}")
    public Result<Complaint> getById(@PathVariable Long id) {
        return Result.success(complaintService.getById(id));
    }

    @PostMapping
    public Result<Complaint> add(@RequestBody Complaint complaint) {
        return Result.success(complaintService.add(complaint));
    }

    @PutMapping
    public Result<Complaint> update(@RequestBody Complaint complaint) {
        return Result.success(complaintService.update(complaint));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        complaintService.delete(id);
        return Result.success();
    }
}