package com.design.backend.service;

import com.design.backend.entity.SysUser;
import com.design.backend.repository.SysUserRepository;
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
public class SysUserService {

    @Autowired
    private SysUserRepository sysUserRepository;

    public Page<SysUser> page(int pageNum, int pageSize, Integer userType, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<SysUser> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            list.add(cb.equal(root.get("deleted"), 0));
            if (userType != null) {
                list.add(cb.equal(root.get("userType"), userType));
            }
            if (keyword != null && !keyword.isBlank()) {
                Predicate p1 = cb.like(root.get("username"), "%" + keyword + "%");
                Predicate p2 = cb.like(root.get("realName"), "%" + keyword + "%");
                Predicate p3 = cb.like(root.get("phone"), "%" + keyword + "%");
                list.add(cb.or(p1, p2, p3));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return sysUserRepository.findAll(spec, pageable);
    }

    public SysUser getById(Long id) {
        return sysUserRepository.findById(id)
                .filter(u -> u.getDeleted() == null || u.getDeleted() == 0)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
    }

    public SysUser getByUsername(String username) {
        return sysUserRepository.findByUsernameAndDeleted(username, 0)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
    }

    public SysUser add(SysUser user) {
        user.setId(null);
        user.setDeleted(0);
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        return sysUserRepository.save(user);
    }

    public SysUser update(SysUser user) {
        SysUser exist = getById(user.getId());
        BeanUtils.copyProperties(user, exist, "id", "createTime", "deleted");
        exist.setUpdateTime(LocalDateTime.now());
        return sysUserRepository.save(exist);
    }

    public void delete(Long id) {
        SysUser exist = getById(id);
        exist.setDeleted(1);
        exist.setUpdateTime(LocalDateTime.now());
        sysUserRepository.save(exist);
    }
}