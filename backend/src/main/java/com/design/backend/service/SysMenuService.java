package com.design.backend.service;

import com.design.backend.entity.SysMenu;
import com.design.backend.repository.SysMenuRepository;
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
public class SysMenuService {

    @Autowired
    private SysMenuRepository sysMenuRepository;

    public Page<SysMenu> page(int pageNum, int pageSize, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<SysMenu> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (keyword != null && !keyword.isBlank()) {
                Predicate p1 = cb.like(root.get("menuName"), "%" + keyword + "%");
                Predicate p2 = cb.like(root.get("path"), "%" + keyword + "%");
                Predicate p3 = cb.like(root.get("perms"), "%" + keyword + "%");
                list.add(cb.or(p1, p2, p3));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return sysMenuRepository.findAll(spec, pageable);
    }

    /** 按父子关系查询全部菜单（前端树形结构用） */
    public List<SysMenu> listAll() {
        return sysMenuRepository.findAll(Sort.by(Sort.Direction.ASC, "sort"));
    }

    public SysMenu getById(Long id) {
        return sysMenuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("菜单不存在"));
    }

    public SysMenu add(SysMenu menu) {
        menu.setId(null);
        menu.setCreateTime(LocalDateTime.now());
        menu.setUpdateTime(LocalDateTime.now());
        return sysMenuRepository.save(menu);
    }

    public SysMenu update(SysMenu menu) {
        SysMenu exist = getById(menu.getId());
        BeanUtils.copyProperties(menu, exist, "id", "createTime");
        exist.setUpdateTime(LocalDateTime.now());
        return sysMenuRepository.save(exist);
    }

    public void delete(Long id) {
        sysMenuRepository.deleteById(id);
    }
}