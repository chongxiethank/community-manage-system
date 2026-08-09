package com.design.backend.service;

import com.design.backend.entity.Welfare;
import com.design.backend.repository.WelfareRepository;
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
public class WelfareService {

    @Autowired
    private WelfareRepository welfareRepository;

    public Page<Welfare> page(int pageNum, int pageSize, Integer status, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<Welfare> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (status != null) {
                list.add(cb.equal(root.get("status"), status));
            }
            if (keyword != null && !keyword.isBlank()) {
                list.add(cb.like(root.get("title"), "%" + keyword + "%"));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return welfareRepository.findAll(spec, pageable);
    }

    public Welfare getById(Long id) {
        return welfareRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("福利不存在"));
    }

    public Welfare add(Welfare welfare) {
        welfare.setId(null);
        welfare.setCreateTime(LocalDateTime.now());
        welfare.setUpdateTime(LocalDateTime.now());
        return welfareRepository.save(welfare);
    }

    public Welfare update(Welfare welfare) {
        Welfare exist = getById(welfare.getId());
        BeanUtils.copyProperties(welfare, exist, "id", "createTime");
        exist.setUpdateTime(LocalDateTime.now());
        return welfareRepository.save(exist);
    }

    public void delete(Long id) {
        welfareRepository.deleteById(id);
    }
}