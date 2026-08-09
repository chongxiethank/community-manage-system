package com.design.backend.service;

import com.design.backend.entity.ActivitySignIn;
import com.design.backend.repository.ActivitySignInRepository;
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
public class ActivitySignInService {

    @Autowired
    private ActivitySignInRepository activitySignInRepository;

    public Page<ActivitySignIn> page(int pageNum, int pageSize, Long activityId, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<ActivitySignIn> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (activityId != null) {
                list.add(cb.equal(root.get("activityId"), activityId));
            }
            if (keyword != null && !keyword.isBlank()) {
                list.add(cb.like(root.get("signInCode"), "%" + keyword + "%"));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return activitySignInRepository.findAll(spec, pageable);
    }

    public ActivitySignIn getById(Long id) {
        return activitySignInRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("签到记录不存在"));
    }

    public ActivitySignIn add(ActivitySignIn signIn) {
        signIn.setId(null);
        signIn.setCreateTime(LocalDateTime.now());
        return activitySignInRepository.save(signIn);
    }

    public ActivitySignIn update(ActivitySignIn signIn) {
        ActivitySignIn exist = getById(signIn.getId());
        BeanUtils.copyProperties(signIn, exist, "id", "createTime");
        return activitySignInRepository.save(exist);
    }

    public void delete(Long id) {
        activitySignInRepository.deleteById(id);
    }
}