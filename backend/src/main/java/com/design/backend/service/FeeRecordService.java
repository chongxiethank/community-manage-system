package com.design.backend.service;

import com.design.backend.entity.FeeRecord;
import com.design.backend.repository.FeeRecordRepository;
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
public class FeeRecordService {

    @Autowired
    private FeeRecordRepository feeRecordRepository;

    public Page<FeeRecord> page(int pageNum, int pageSize, Long userId, Integer status) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<FeeRecord> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (userId != null) {
                list.add(cb.equal(root.get("userId"), userId));
            }
            if (status != null) {
                list.add(cb.equal(root.get("status"), status));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return feeRecordRepository.findAll(spec, pageable);
    }

    public FeeRecord getById(Long id) {
        return feeRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("收费记录不存在"));
    }

    public FeeRecord add(FeeRecord feeRecord) {
        feeRecord.setId(null);
        feeRecord.setCreateTime(LocalDateTime.now());
        feeRecord.setUpdateTime(LocalDateTime.now());
        return feeRecordRepository.save(feeRecord);
    }

    public FeeRecord update(FeeRecord feeRecord) {
        FeeRecord exist = getById(feeRecord.getId());
        BeanUtils.copyProperties(feeRecord, exist, "id", "createTime");
        exist.setUpdateTime(LocalDateTime.now());
        return feeRecordRepository.save(exist);
    }

    public void delete(Long id) {
        feeRecordRepository.deleteById(id);
    }
}