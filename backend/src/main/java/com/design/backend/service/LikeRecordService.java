package com.design.backend.service;

import com.design.backend.entity.LikeRecord;
import com.design.backend.repository.LikeRecordRepository;
import jakarta.persistence.criteria.Predicate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class LikeRecordService {

    @Autowired
    private LikeRecordRepository likeRecordRepository;

    public Page<LikeRecord> page(int pageNum, int pageSize, String targetType, Long targetId, Long userId) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<LikeRecord> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (targetType != null && !targetType.isBlank()) {
                list.add(cb.equal(root.get("targetType"), targetType));
            }
            if (targetId != null) {
                list.add(cb.equal(root.get("targetId"), targetId));
            }
            if (userId != null) {
                list.add(cb.equal(root.get("userId"), userId));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return likeRecordRepository.findAll(spec, pageable);
    }

    public LikeRecord getById(Long id) {
        return likeRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("点赞记录不存在"));
    }

    public LikeRecord add(LikeRecord likeRecord) {
        likeRecord.setId(null);
        likeRecord.setCreateTime(LocalDateTime.now());
        return likeRecordRepository.save(likeRecord);
    }

    public void delete(Long id) {
        likeRecordRepository.deleteById(id);
    }
}