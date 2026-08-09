package com.design.backend.service;

import com.design.backend.entity.Volunteer;
import com.design.backend.repository.VolunteerRepository;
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
public class VolunteerService {

    @Autowired
    private VolunteerRepository volunteerRepository;

    public Page<Volunteer> page(int pageNum, int pageSize, Integer status, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<Volunteer> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (status != null) {
                list.add(cb.equal(root.get("status"), status));
            }
            if (keyword != null && !keyword.isBlank()) {
                Predicate p1 = cb.like(root.get("realName"), "%" + keyword + "%");
                Predicate p2 = cb.like(root.get("phone"), "%" + keyword + "%");
                Predicate p3 = cb.like(root.get("skill"), "%" + keyword + "%");
                list.add(cb.or(p1, p2, p3));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return volunteerRepository.findAll(spec, pageable);
    }

    public Volunteer getById(Long id) {
        return volunteerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("志愿者不存在"));
    }

    public Volunteer add(Volunteer volunteer) {
        volunteer.setId(null);
        volunteer.setCreateTime(LocalDateTime.now());
        volunteer.setUpdateTime(LocalDateTime.now());
        return volunteerRepository.save(volunteer);
    }

    public Volunteer update(Volunteer volunteer) {
        Volunteer exist = getById(volunteer.getId());
        BeanUtils.copyProperties(volunteer, exist, "id", "createTime");
        exist.setUpdateTime(LocalDateTime.now());
        return volunteerRepository.save(exist);
    }

    public void delete(Long id) {
        volunteerRepository.deleteById(id);
    }
}