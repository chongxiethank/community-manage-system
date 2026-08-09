package com.design.backend.service;

import com.design.backend.entity.Activity;
import com.design.backend.repository.ActivityRepository;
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
public class ActivityService {

    @Autowired
    private ActivityRepository activityRepository;

    public Page<Activity> page(int pageNum, int pageSize, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<Activity> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            list.add(cb.equal(root.get("deleted"), 0));
            if (keyword != null && !keyword.isBlank()) {
                Predicate p1 = cb.like(root.get("title"), "%" + keyword + "%");
                Predicate p2 = cb.like(root.get("category"), "%" + keyword + "%");
                Predicate p3 = cb.like(root.get("location"), "%" + keyword + "%");
                list.add(cb.or(p1, p2, p3));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return activityRepository.findAll(spec, pageable);
    }

    public Activity getById(Long id) {
        return activityRepository.findById(id)
                .filter(a -> a.getDeleted() == null || a.getDeleted() == 0)
                .orElseThrow(() -> new RuntimeException("活动不存在"));
    }

    public Activity add(Activity activity) {
        activity.setId(null);
        activity.setDeleted(0);
        activity.setCreateTime(LocalDateTime.now());
        activity.setUpdateTime(LocalDateTime.now());
        return activityRepository.save(activity);
    }

    public Activity update(Activity activity) {
        Activity exist = getById(activity.getId());
        BeanUtils.copyProperties(activity, exist, "id", "createTime", "deleted");
        exist.setUpdateTime(LocalDateTime.now());
        return activityRepository.save(exist);
    }

    public void delete(Long id) {
        Activity exist = getById(id);
        exist.setDeleted(1);
        exist.setUpdateTime(LocalDateTime.now());
        activityRepository.save(exist);
    }
}