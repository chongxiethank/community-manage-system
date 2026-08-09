package com.design.backend.service;

import com.design.backend.entity.PointsDetail;
import com.design.backend.repository.PointsDetailRepository;
import jakarta.persistence.criteria.Predicate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PointsDetailService {

    @Autowired
    private PointsDetailRepository pointsDetailRepository;

    public Page<PointsDetail> page(int pageNum, int pageSize, Long userId, Integer changeType, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<PointsDetail> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (userId != null) {
                list.add(cb.equal(root.get("userId"), userId));
            }
            if (changeType != null) {
                list.add(cb.equal(root.get("changeType"), changeType));
            }
            if (keyword != null && !keyword.isBlank()) {
                Predicate p1 = cb.like(root.get("changeReason"), "%" + keyword + "%");
                Predicate p2 = cb.like(root.get("bizType"), "%" + keyword + "%");
                list.add(cb.or(p1, p2));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return pointsDetailRepository.findAll(spec, pageable);
    }

    public PointsDetail getById(Long id) {
        return pointsDetailRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("积分明细不存在"));
    }

    public PointsDetail add(PointsDetail detail) {
        detail.setId(null);
        detail.setCreateTime(LocalDateTime.now());
        return pointsDetailRepository.save(detail);
    }

    public void delete(Long id) {
        pointsDetailRepository.deleteById(id);
    }
}