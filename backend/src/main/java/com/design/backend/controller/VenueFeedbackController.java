package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.VenueFeedback;
import com.design.backend.service.VenueFeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/venueFeedback")
public class VenueFeedbackController {

    @Autowired
    private VenueFeedbackService venueFeedbackService;

    @GetMapping("/page")
    public Result<Page<VenueFeedback>> page(@RequestParam(defaultValue = "1") int pageNum,
                                            @RequestParam(defaultValue = "10") int pageSize,
                                            @RequestParam(required = false) Long venueId,
                                            @RequestParam(required = false) Integer status,
                                            @RequestParam(required = false) String keyword) {
        return Result.success(venueFeedbackService.page(pageNum, pageSize, venueId, status, keyword));
    }

    @GetMapping("/{id}")
    public Result<VenueFeedback> getById(@PathVariable Long id) {
        return Result.success(venueFeedbackService.getById(id));
    }

    @PostMapping
    public Result<VenueFeedback> add(@RequestBody VenueFeedback feedback) {
        return Result.success(venueFeedbackService.add(feedback));
    }

    @PutMapping
    public Result<VenueFeedback> update(@RequestBody VenueFeedback feedback) {
        return Result.success(venueFeedbackService.update(feedback));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        venueFeedbackService.delete(id);
        return Result.success();
    }
}