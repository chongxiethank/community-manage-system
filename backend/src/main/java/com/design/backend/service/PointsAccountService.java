package com.design.backend.service;

import com.design.backend.entity.PointsAccount;
import com.design.backend.repository.PointsAccountRepository;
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
public class PointsAccountService {

    @Autowired
    private PointsAccountRepository pointsAccountRepository;

    public Page<PointsAccount> page(int pageNum, int pageSize, Long userId) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<PointsAccount> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (userId != null) {
                list.add(cb.equal(root.get("userId"), userId));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return pointsAccountRepository.findAll(spec, pageable);
    }

    public PointsAccount getByUserId(Long userId) {
        return pointsAccountRepository.findOne((root, query, cb) ->
                        cb.equal(root.get("userId"), userId))
                .orElseThrow(() -> new RuntimeException("积分账户不存在"));
    }

    public PointsAccount getById(Long id) {
        return pointsAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("积分账户不存在"));
    }

    public PointsAccount add(PointsAccount account) {
        account.setId(null);
        account.setCreateTime(LocalDateTime.now());
        account.setUpdateTime(LocalDateTime.now());
        return pointsAccountRepository.save(account);
    }

    public PointsAccount update(PointsAccount account) {
        PointsAccount exist = getById(account.getId());
        BeanUtils.copyProperties(account, exist, "id", "createTime");
        exist.setUpdateTime(LocalDateTime.now());
        return pointsAccountRepository.save(exist);
    }

    public void delete(Long id) {
        pointsAccountRepository.deleteById(id);
    }
}