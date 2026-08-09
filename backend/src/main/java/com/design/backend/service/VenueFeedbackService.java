package com.design.backend.service;

import com.design.backend.entity.VenueFeedback;
import com.design.backend.repository.VenueFeedbackRepository;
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
public class VenueFeedbackService {

    @Autowired
    private VenueFeedbackRepository venueFeedbackRepository;

    public Page<VenueFeedback> page(int pageNum, int pageSize, Long venueId, Integer status, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<VenueFeedback> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (venueId != null) {
                list.add(cb.equal(root.get("venueId"), venueId));
            }
            if (status != null) {
                list.add(cb.equal(root.get("status"), status));
            }
            if (keyword != null && !keyword.isBlank()) {
                Predicate p1 = cb.like(root.get("feedbackType"), "%" + keyword + "%");
                Predicate p2 = cb.like(root.get("content"), "%" + keyword + "%");
                list.add(cb.or(p1, p2));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return venueFeedbackRepository.findAll(spec, pageable);
    }

    public VenueFeedback getById(Long id) {
        return venueFeedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("反馈不存在"));
    }

    public VenueFeedback add(VenueFeedback feedback) {
        feedback.setId(null);
        feedback.setCreateTime(LocalDateTime.now());
        feedback.setUpdateTime(LocalDateTime.now());
        return venueFeedbackRepository.save(feedback);
    }

    public VenueFeedback update(VenueFeedback feedback) {
        VenueFeedback exist = getById(feedback.getId());
        BeanUtils.copyProperties(feedback, exist, "id", "createTime");
        exist.setUpdateTime(LocalDateTime.now());
        return venueFeedbackRepository.save(exist);
    }

    public void delete(Long id) {
        venueFeedbackRepository.deleteById(id);
    }
}