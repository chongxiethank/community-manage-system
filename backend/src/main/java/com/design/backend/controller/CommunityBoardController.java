package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.CommunityBoard;
import com.design.backend.service.CommunityBoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/communityBoard")
public class CommunityBoardController {

    @Autowired
    private CommunityBoardService communityBoardService;

    @GetMapping("/page")
    public Result<Page<CommunityBoard>> page(@RequestParam(defaultValue = "1") int pageNum,
                                             @RequestParam(defaultValue = "10") int pageSize,
                                             @RequestParam(required = false) String keyword) {
        return Result.success(communityBoardService.page(pageNum, pageSize, keyword));
    }

    @GetMapping("/{id}")
    public Result<CommunityBoard> getById(@PathVariable Long id) {
        return Result.success(communityBoardService.getById(id));
    }

    @PostMapping
    public Result<CommunityBoard> add(@RequestBody CommunityBoard board) {
        return Result.success(communityBoardService.add(board));
    }

    @PutMapping
    public Result<CommunityBoard> update(@RequestBody CommunityBoard board) {
        return Result.success(communityBoardService.update(board));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        communityBoardService.delete(id);
        return Result.success();
    }
}