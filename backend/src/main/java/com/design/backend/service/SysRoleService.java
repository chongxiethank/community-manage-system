package com.design.backend.service;

import com.design.backend.entity.SysRole;
import com.design.backend.repository.SysRoleRepository;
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
public class SysRoleService {

    @Autowired
    private SysRoleRepository sysRoleRepository;

    public Page<SysRole> page(int pageNum, int pageSize, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<SysRole> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (keyword != null && !keyword.isBlank()) {
                Predicate p1 = cb.like(root.get("roleCode"), "%" + keyword + "%");
                Predicate p2 = cb.like(root.get("roleName"), "%" + keyword + "%");
                list.add(cb.or(p1, p2));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return sysRoleRepository.findAll(spec, pageable);
    }

    public List<SysRole> listAll() {
        return sysRoleRepository.findAll();
    }

    public SysRole getById(Long id) {
        return sysRoleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("角色不存在"));
    }

    public SysRole add(SysRole role) {
        role.setId(null);
        role.setCreateTime(LocalDateTime.now());
        role.setUpdateTime(LocalDateTime.now());
        return sysRoleRepository.save(role);
    }

    public SysRole update(SysRole role) {
        SysRole exist = getById(role.getId());
        BeanUtils.copyProperties(role, exist, "id", "createTime");
        exist.setUpdateTime(LocalDateTime.now());
        return sysRoleRepository.save(exist);
    }

    public void delete(Long id) {
        sysRoleRepository.deleteById(id);
    }
}