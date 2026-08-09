package com.design.backend.service;

import com.design.backend.entity.Venue;
import com.design.backend.repository.VenueRepository;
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
public class VenueService {

    @Autowired
    private VenueRepository venueRepository;

    public Page<Venue> page(int pageNum, int pageSize, Integer status, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<Venue> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            list.add(cb.equal(root.get("deleted"), 0));
            if (status != null) {
                list.add(cb.equal(root.get("status"), status));
            }
            if (keyword != null && !keyword.isBlank()) {
                list.add(cb.like(root.get("name"), "%" + keyword + "%"));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return venueRepository.findAll(spec, pageable);
    }

    public Venue getById(Long id) {
        return venueRepository.findById(id)
                .filter(v -> v.getDeleted() == null || v.getDeleted() == 0)
                .orElseThrow(() -> new RuntimeException("场地不存在"));
    }

    public Venue add(Venue venue) {
        venue.setId(null);
        venue.setDeleted(0);
        venue.setCreateTime(LocalDateTime.now());
        venue.setUpdateTime(LocalDateTime.now());
        return venueRepository.save(venue);
    }

    public Venue update(Venue venue) {
        Venue exist = getById(venue.getId());
        BeanUtils.copyProperties(venue, exist, "id", "createTime", "deleted");
        exist.setUpdateTime(LocalDateTime.now());
        return venueRepository.save(exist);
    }

    public void delete(Long id) {
        Venue exist = getById(id);
        exist.setDeleted(1);
        exist.setUpdateTime(LocalDateTime.now());
        venueRepository.save(exist);
    }
}