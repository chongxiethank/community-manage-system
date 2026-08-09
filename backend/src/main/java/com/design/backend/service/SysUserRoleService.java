package com.design.backend.service;

import com.design.backend.entity.SysUserRole;
import com.design.backend.repository.SysUserRoleRepository;
import jakarta.persistence.criteria.Predicate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class SysUserRoleService {

    @Autowired
    private SysUserRoleRepository sysUserRoleRepository;

    public Page<SysUserRole> page(int pageNum, int pageSize, Long userId) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<SysUserRole> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (userId != null) {
                list.add(cb.equal(root.get("userId"), userId));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return sysUserRoleRepository.findAll(spec, pageable);
    }

    public List<SysUserRole> listByUserId(Long userId) {
        return sysUserRoleRepository.findByUserId(userId);
    }

    public SysUserRole getById(Long id) {
        return sysUserRoleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("用户角色关联不存在"));
    }

    public SysUserRole add(SysUserRole userRole) {
        userRole.setId(null);
        userRole.setCreateTime(LocalDateTime.now());
        return sysUserRoleRepository.save(userRole);
    }

    public void delete(Long id) {
        sysUserRoleRepository.deleteById(id);
    }

    /** 给用户重新分配角色 */
    public void assignRoles(Long userId, List<Long> roleIds) {
        List<SysUserRole> old = listByUserId(userId);
        sysUserRoleRepository.deleteAll(old);
        for (Long roleId : roleIds) {
            sysUserRoleRepository.save(new SysUserRole(null, userId, roleId, LocalDateTime.now()));
        }
    }
}