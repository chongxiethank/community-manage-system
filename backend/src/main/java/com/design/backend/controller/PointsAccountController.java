package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.PointsAccount;
import com.design.backend.service.PointsAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pointsAccount")
public class PointsAccountController {

    @Autowired
    private PointsAccountService pointsAccountService;

    @GetMapping("/page")
    public Result<Page<PointsAccount>> page(@RequestParam(defaultValue = "1") int pageNum,
                                            @RequestParam(defaultValue = "10") int pageSize,
                                            @RequestParam(required = false) Long userId) {
        return Result.success(pointsAccountService.page(pageNum, pageSize, userId));
    }

    @GetMapping("/user/{userId}")
    public Result<PointsAccount> getByUserId(@PathVariable Long userId) {
        return Result.success(pointsAccountService.getByUserId(userId));
    }

    @GetMapping("/{id}")
    public Result<PointsAccount> getById(@PathVariable Long id) {
        return Result.success(pointsAccountService.getById(id));
    }

    @PostMapping
    public Result<PointsAccount> add(@RequestBody PointsAccount account) {
        return Result.success(pointsAccountService.add(account));
    }

    @PutMapping
    public Result<PointsAccount> update(@RequestBody PointsAccount account) {
        return Result.success(pointsAccountService.update(account));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        pointsAccountService.delete(id);
        return Result.success();
    }
}