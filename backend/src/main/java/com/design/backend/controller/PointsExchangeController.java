package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.PointsExchange;
import com.design.backend.service.PointsExchangeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pointsExchange")
public class PointsExchangeController {

    @Autowired
    private PointsExchangeService pointsExchangeService;

    @GetMapping("/page")
    public Result<Page<PointsExchange>> page(@RequestParam(defaultValue = "1") int pageNum,
                                             @RequestParam(defaultValue = "10") int pageSize,
                                             @RequestParam(required = false) Long userId,
                                             @RequestParam(required = false) Integer status,
                                             @RequestParam(required = false) String keyword) {
        return Result.success(pointsExchangeService.page(pageNum, pageSize, userId, status, keyword));
    }

    @GetMapping("/{id}")
    public Result<PointsExchange> getById(@PathVariable Long id) {
        return Result.success(pointsExchangeService.getById(id));
    }

    @PostMapping
    public Result<PointsExchange> add(@RequestBody PointsExchange exchange) {
        return Result.success(pointsExchangeService.add(exchange));
    }

    @PutMapping
    public Result<PointsExchange> update(@RequestBody PointsExchange exchange) {
        return Result.success(pointsExchangeService.update(exchange));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        pointsExchangeService.delete(id);
        return Result.success();
    }
}