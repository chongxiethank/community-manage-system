package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.PointsGoods;
import com.design.backend.service.PointsGoodsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pointsGoods")
public class PointsGoodsController {

    @Autowired
    private PointsGoodsService pointsGoodsService;

    @GetMapping("/page")
    public Result<Page<PointsGoods>> page(@RequestParam(defaultValue = "1") int pageNum,
                                          @RequestParam(defaultValue = "10") int pageSize,
                                          @RequestParam(required = false) Integer goodsType,
                                          @RequestParam(required = false) Integer status,
                                          @RequestParam(required = false) String keyword) {
        return Result.success(pointsGoodsService.page(pageNum, pageSize, goodsType, status, keyword));
    }

    @GetMapping("/{id}")
    public Result<PointsGoods> getById(@PathVariable Long id) {
        return Result.success(pointsGoodsService.getById(id));
    }

    @PostMapping
    public Result<PointsGoods> add(@RequestBody PointsGoods goods) {
        return Result.success(pointsGoodsService.add(goods));
    }

    @PutMapping
    public Result<PointsGoods> update(@RequestBody PointsGoods goods) {
        return Result.success(pointsGoodsService.update(goods));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        pointsGoodsService.delete(id);
        return Result.success();
    }
}