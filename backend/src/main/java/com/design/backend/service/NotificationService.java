package com.design.backend.service;

import com.design.backend.entity.Notification;
import com.design.backend.repository.NotificationRepository;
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
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    public Page<Notification> page(int pageNum, int pageSize, Long userId, Integer isRead, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<Notification> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (userId != null) {
                list.add(cb.equal(root.get("userId"), userId));
            }
            if (isRead != null) {
                list.add(cb.equal(root.get("isRead"), isRead));
            }
            if (keyword != null && !keyword.isBlank()) {
                list.add(cb.like(root.get("title"), "%" + keyword + "%"));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return notificationRepository.findAll(spec, pageable);
    }

    public Notification getById(Long id) {
        return notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("通知不存在"));
    }

    public Notification add(Notification notification) {
        notification.setId(null);
        notification.setCreateTime(LocalDateTime.now());
        return notificationRepository.save(notification);
    }

    public Notification update(Notification notification) {
        Notification exist = getById(notification.getId());
        BeanUtils.copyProperties(notification, exist, "id", "createTime");
        return notificationRepository.save(exist);
    }

    public void delete(Long id) {
        notificationRepository.deleteById(id);
    }
}