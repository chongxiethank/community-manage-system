package com.design.backend.service;

import com.design.backend.entity.VolunteerRecruit;
import com.design.backend.repository.VolunteerRecruitRepository;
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
public class VolunteerRecruitService {

    @Autowired
    private VolunteerRecruitRepository volunteerRecruitRepository;

    public Page<VolunteerRecruit> page(int pageNum, int pageSize, Integer status, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<VolunteerRecruit> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (status != null) {
                list.add(cb.equal(root.get("status"), status));
            }
            if (keyword != null && !keyword.isBlank()) {
                Predicate p1 = cb.like(root.get("title"), "%" + keyword + "%");
                Predicate p2 = cb.like(root.get("recruitType"), "%" + keyword + "%");
                list.add(cb.or(p1, p2));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return volunteerRecruitRepository.findAll(spec, pageable);
    }

    public VolunteerRecruit getById(Long id) {
        return volunteerRecruitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("招募信息不存在"));
    }

    public VolunteerRecruit add(VolunteerRecruit recruit) {
        recruit.setId(null);
        recruit.setCreateTime(LocalDateTime.now());
        recruit.setUpdateTime(LocalDateTime.now());
        return volunteerRecruitRepository.save(recruit);
    }

    public VolunteerRecruit update(VolunteerRecruit recruit) {
        VolunteerRecruit exist = getById(recruit.getId());
        BeanUtils.copyProperties(recruit, exist, "id", "createTime");
        exist.setUpdateTime(LocalDateTime.now());
        return volunteerRecruitRepository.save(exist);
    }

    public void delete(Long id) {
        volunteerRecruitRepository.deleteById(id);
    }
}