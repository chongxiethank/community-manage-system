package com.design.backend.service;

import com.design.backend.entity.PointsGoods;
import com.design.backend.repository.PointsGoodsRepository;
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
public class PointsGoodsService {

    @Autowired
    private PointsGoodsRepository pointsGoodsRepository;

    public Page<PointsGoods> page(int pageNum, int pageSize, Integer goodsType, Integer status, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<PointsGoods> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (goodsType != null) {
                list.add(cb.equal(root.get("goodsType"), goodsType));
            }
            if (status != null) {
                list.add(cb.equal(root.get("status"), status));
            }
            if (keyword != null && !keyword.isBlank()) {
                Predicate p1 = cb.like(root.get("name"), "%" + keyword + "%");
                Predicate p2 = cb.like(root.get("description"), "%" + keyword + "%");
                list.add(cb.or(p1, p2));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return pointsGoodsRepository.findAll(spec, pageable);
    }

    public PointsGoods getById(Long id) {
        return pointsGoodsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("商品不存在"));
    }

    public PointsGoods add(PointsGoods goods) {
        goods.setId(null);
        goods.setCreateTime(LocalDateTime.now());
        goods.setUpdateTime(LocalDateTime.now());
        return pointsGoodsRepository.save(goods);
    }

    public PointsGoods update(PointsGoods goods) {
        PointsGoods exist = getById(goods.getId());
        BeanUtils.copyProperties(goods, exist, "id", "createTime");
        exist.setUpdateTime(LocalDateTime.now());
        return pointsGoodsRepository.save(exist);
    }

    public void delete(Long id) {
        pointsGoodsRepository.deleteById(id);
    }
}