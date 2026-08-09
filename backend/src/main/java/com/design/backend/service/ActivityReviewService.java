package com.design.backend.service;

import com.design.backend.entity.ActivityReview;
import com.design.backend.repository.ActivityReviewRepository;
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
public class ActivityReviewService {

    @Autowired
    private ActivityReviewRepository activityReviewRepository;

    public Page<ActivityReview> page(int pageNum, int pageSize, Long activityId, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<ActivityReview> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (activityId != null) {
                list.add(cb.equal(root.get("activityId"), activityId));
            }
            if (keyword != null && !keyword.isBlank()) {
                list.add(cb.like(root.get("title"), "%" + keyword + "%"));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return activityReviewRepository.findAll(spec, pageable);
    }

    public ActivityReview getById(Long id) {
        return activityReviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("素材不存在"));
    }

    public ActivityReview add(ActivityReview review) {
        review.setId(null);
        review.setCreateTime(LocalDateTime.now());
        return activityReviewRepository.save(review);
    }

    public ActivityReview update(ActivityReview review) {
        ActivityReview exist = getById(review.getId());
        BeanUtils.copyProperties(review, exist, "id", "createTime");
        return activityReviewRepository.save(exist);
    }

    public void delete(Long id) {
        activityReviewRepository.deleteById(id);
    }
}