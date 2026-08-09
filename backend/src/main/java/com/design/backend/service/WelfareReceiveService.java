package com.design.backend.service;

import com.design.backend.entity.WelfareReceive;
import com.design.backend.repository.WelfareReceiveRepository;
import jakarta.persistence.criteria.Predicate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class WelfareReceiveService {

    @Autowired
    private WelfareReceiveRepository welfareReceiveRepository;

    public Page<WelfareReceive> page(int pageNum, int pageSize, Long welfareId, Long userId, Integer status, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<WelfareReceive> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (welfareId != null) {
                list.add(cb.equal(root.get("welfareId"), welfareId));
            }
            if (userId != null) {
                list.add(cb.equal(root.get("userId"), userId));
            }
            if (status != null) {
                list.add(cb.equal(root.get("status"), status));
            }
            if (keyword != null && !keyword.isBlank()) {
                list.add(cb.like(root.get("receiveCode"), "%" + keyword + "%"));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return welfareReceiveRepository.findAll(spec, pageable);
    }

    public WelfareReceive getById(Long id) {
        return welfareReceiveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("领取记录不存在"));
    }

    public WelfareReceive add(WelfareReceive receive) {
        receive.setId(null);
        receive.setCreateTime(LocalDateTime.now());
        return welfareReceiveRepository.save(receive);
    }

    public WelfareReceive update(WelfareReceive receive) {
        WelfareReceive exist = getById(receive.getId());
        org.springframework.beans.BeanUtils.copyProperties(receive, exist, "id", "createTime");
        return welfareReceiveRepository.save(exist);
    }

    public void delete(Long id) {
        welfareReceiveRepository.deleteById(id);
    }
}