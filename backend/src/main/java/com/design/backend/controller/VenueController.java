package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.Venue;
import com.design.backend.service.VenueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/venue")
public class VenueController {

    @Autowired
    private VenueService venueService;

    @GetMapping("/page")
    public Result<Page<Venue>> page(@RequestParam(defaultValue = "1") int pageNum,
                                    @RequestParam(defaultValue = "10") int pageSize,
                                    @RequestParam(required = false) Integer status,
                                    @RequestParam(required = false) String keyword) {
        return Result.success(venueService.page(pageNum, pageSize, status, keyword));
    }

    @GetMapping("/{id}")
    public Result<Venue> getById(@PathVariable Long id) {
        return Result.success(venueService.getById(id));
    }

    @PostMapping
    public Result<Venue> add(@RequestBody Venue venue) {
        return Result.success(venueService.add(venue));
    }

    @PutMapping
    public Result<Venue> update(@RequestBody Venue venue) {
        return Result.success(venueService.update(venue));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        venueService.delete(id);
        return Result.success();
    }
}