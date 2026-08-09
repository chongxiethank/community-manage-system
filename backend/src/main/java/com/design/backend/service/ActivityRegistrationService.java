package com.design.backend.service;

import com.design.backend.entity.ActivityRegistration;
import com.design.backend.repository.ActivityRegistrationRepository;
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
public class ActivityRegistrationService {

    @Autowired
    private ActivityRegistrationRepository registrationRepository;

    /** 按活动ID筛选更实用：?activityId=1&status=1 */
    public Page<ActivityRegistration> page(int pageNum, int pageSize, Long activityId, Integer status) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<ActivityRegistration> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            list.add(cb.equal(root.get("deleted"), 0));
            if (activityId != null) {
                list.add(cb.equal(root.get("activityId"), activityId));
            }
            if (status != null) {
                list.add(cb.equal(root.get("status"), status));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return registrationRepository.findAll(spec, pageable);
    }

    public ActivityRegistration getById(Long id) {
        return registrationRepository.findById(id)
                .filter(r -> r.getDeleted() == null || r.getDeleted() == 0)
                .orElseThrow(() -> new RuntimeException("报名记录不存在"));
    }

    public ActivityRegistration add(ActivityRegistration registration) {
        registration.setId(null);
        registration.setDeleted(0);
        registration.setCreateTime(LocalDateTime.now());
        registration.setUpdateTime(LocalDateTime.now());
        return registrationRepository.save(registration);
    }

    public ActivityRegistration update(ActivityRegistration registration) {
        ActivityRegistration exist = getById(registration.getId());
        BeanUtils.copyProperties(registration, exist, "id", "createTime", "deleted");
        exist.setUpdateTime(LocalDateTime.now());
        return registrationRepository.save(exist);
    }

    public void delete(Long id) {
        ActivityRegistration exist = getById(id);
        exist.setDeleted(1);
        exist.setUpdateTime(LocalDateTime.now());
        registrationRepository.save(exist);
    }
}