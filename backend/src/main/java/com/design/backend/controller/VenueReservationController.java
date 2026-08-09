package com.design.backend.controller;

import com.design.backend.common.Result;
import com.design.backend.entity.VenueReservation;
import com.design.backend.service.VenueReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/venueReservation")
public class VenueReservationController {

    @Autowired
    private VenueReservationService venueReservationService;

    @GetMapping("/page")
    public Result<Page<VenueReservation>> page(@RequestParam(defaultValue = "1") int pageNum,
                                               @RequestParam(defaultValue = "10") int pageSize,
                                               @RequestParam(required = false) Long venueId,
                                               @RequestParam(required = false) Long userId,
                                               @RequestParam(required = false) Integer status,
                                               @RequestParam(required = false) String keyword) {
        return Result.success(venueReservationService.page(pageNum, pageSize, venueId, userId, status, keyword));
    }

    @GetMapping("/{id}")
    public Result<VenueReservation> getById(@PathVariable Long id) {
        return Result.success(venueReservationService.getById(id));
    }

    @PostMapping
    public Result<VenueReservation> add(@RequestBody VenueReservation reservation) {
        return Result.success(venueReservationService.add(reservation));
    }

    @PutMapping
    public Result<VenueReservation> update(@RequestBody VenueReservation reservation) {
        return Result.success(venueReservationService.update(reservation));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        venueReservationService.delete(id);
        return Result.success();
    }
}