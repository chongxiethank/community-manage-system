package com.design.backend.service;

import com.design.backend.entity.PointsExchange;
import com.design.backend.repository.PointsExchangeRepository;
import jakarta.persistence.criteria.Predicate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PointsExchangeService {

    @Autowired
    private PointsExchangeRepository pointsExchangeRepository;

    public Page<PointsExchange> page(int pageNum, int pageSize, Long userId, Integer status, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<PointsExchange> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (userId != null) {
                list.add(cb.equal(root.get("userId"), userId));
            }
            if (status != null) {
                list.add(cb.equal(root.get("status"), status));
            }
            if (keyword != null && !keyword.isBlank()) {
                list.add(cb.like(root.get("exchangeCode"), "%" + keyword + "%"));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return pointsExchangeRepository.findAll(spec, pageable);
    }

    public PointsExchange getById(Long id) {
        return pointsExchangeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("兑换记录不存在"));
    }

    public PointsExchange add(PointsExchange exchange) {
        exchange.setId(null);
        exchange.setCreateTime(LocalDateTime.now());
        return pointsExchangeRepository.save(exchange);
    }

    public PointsExchange update(PointsExchange exchange) {
        PointsExchange exist = getById(exchange.getId());
        org.springframework.beans.BeanUtils.copyProperties(exchange, exist, "id", "createTime");
        return pointsExchangeRepository.save(exist);
    }

    public void delete(Long id) {
        pointsExchangeRepository.deleteById(id);
    }
}