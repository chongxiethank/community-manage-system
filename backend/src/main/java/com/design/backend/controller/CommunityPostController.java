package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.CommunityPost;
import com.design.backend.service.CommunityPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/communityPost")
public class CommunityPostController {

    @Autowired
    private CommunityPostService communityPostService;

    @GetMapping("/page")
    public Result<Page<CommunityPost>> page(@RequestParam(defaultValue = "1") int pageNum,
                                            @RequestParam(defaultValue = "10") int pageSize,
                                            @RequestParam(required = false) Long boardId,
                                            @RequestParam(required = false) String keyword) {
        return Result.success(communityPostService.page(pageNum, pageSize, boardId, keyword));
    }

    @GetMapping("/{id}")
    public Result<CommunityPost> getById(@PathVariable Long id) {
        return Result.success(communityPostService.getById(id));
    }

    @PostMapping
    public Result<CommunityPost> add(@RequestBody CommunityPost post) {
        return Result.success(communityPostService.add(post));
    }

    @PutMapping
    public Result<CommunityPost> update(@RequestBody CommunityPost post) {
        return Result.success(communityPostService.update(post));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        communityPostService.delete(id);
        return Result.success();
    }
}