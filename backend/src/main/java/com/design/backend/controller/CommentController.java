package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.Comment;
import com.design.backend.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comment")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @GetMapping("/page")
    public Result<Page<Comment>> page(@RequestParam(defaultValue = "1") int pageNum,
                                      @RequestParam(defaultValue = "10") int pageSize,
                                      @RequestParam(required = false) String targetType,
                                      @RequestParam(required = false) Long targetId,
                                      @RequestParam(required = false) String keyword) {
        return Result.success(commentService.page(pageNum, pageSize, targetType, targetId, keyword));
    }

    @GetMapping("/{id}")
    public Result<Comment> getById(@PathVariable Long id) {
        return Result.success(commentService.getById(id));
    }

    @PostMapping
    public Result<Comment> add(@RequestBody Comment comment) {
        return Result.success(commentService.add(comment));
    }

    @PutMapping
    public Result<Comment> update(@RequestBody Comment comment) {
        return Result.success(commentService.update(comment));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        commentService.delete(id);
        return Result.success();
    }
}