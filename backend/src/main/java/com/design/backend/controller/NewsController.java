package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.News;
import com.design.backend.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/news")
public class NewsController {

    @Autowired
    private NewsService newsService;

    @GetMapping("/page")
    public Result<Page<News>> page(@RequestParam(defaultValue = "1") int pageNum,
                                   @RequestParam(defaultValue = "10") int pageSize,
                                   @RequestParam(required = false) Integer status,
                                   @RequestParam(required = false) String keyword) {
        return Result.success(newsService.page(pageNum, pageSize, status, keyword));
    }

    @GetMapping("/{id}")
    public Result<News> getById(@PathVariable Long id) {
        return Result.success(newsService.getById(id));
    }

    @PostMapping
    public Result<News> add(@RequestBody News news) {
        return Result.success(newsService.add(news));
    }

    @PutMapping
    public Result<News> update(@RequestBody News news) {
        return Result.success(newsService.update(news));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        newsService.delete(id);
        return Result.success();
    }
}