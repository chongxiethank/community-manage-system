package com.design.backend.service;

import com.design.backend.entity.VenueReservation;
import com.design.backend.repository.VenueReservationRepository;
import jakarta.persistence.criteria.Predicate;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class VenueReservationService {

    @Autowired
    private VenueReservationRepository venueReservationRepository;

    public Page<VenueReservation> page(int pageNum, int pageSize, Long venueId, Long userId, Integer status, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<VenueReservation> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            list.add(cb.equal(root.get("deleted"), 0));
            if (venueId != null) {
                list.add(cb.equal(root.get("venueId"), venueId));
            }
            if (userId != null) {
                list.add(cb.equal(root.get("userId"), userId));
            }
            if (status != null) {
                list.add(cb.equal(root.get("status"), status));
            }
            if (keyword != null && !keyword.isBlank()) {
                list.add(cb.like(root.get("purpose"), "%" + keyword + "%"));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return venueReservationRepository.findAll(spec, pageable);
    }

    public VenueReservation getById(Long id) {
        return venueReservationRepository.findById(id)
                .filter(r -> r.getDeleted() == null || r.getDeleted() == 0)
                .orElseThrow(() -> new RuntimeException("预约不存在"));
    }

    public VenueReservation add(VenueReservation reservation) {
        reservation.setId(null);
        reservation.setDeleted(0);
        reservation.setCreateTime(LocalDateTime.now());
        reservation.setUpdateTime(LocalDateTime.now());
        return venueReservationRepository.save(reservation);
    }

    public VenueReservation update(VenueReservation reservation) {
        VenueReservation exist = getById(reservation.getId());
        BeanUtils.copyProperties(reservation, exist, "id", "createTime", "deleted");
        exist.setUpdateTime(LocalDateTime.now());
        return venueReservationRepository.save(exist);
    }

    public void delete(Long id) {
        VenueReservation exist = getById(id);
        exist.setDeleted(1);
        exist.setUpdateTime(LocalDateTime.now());
        venueReservationRepository.save(exist);
    }
}