package com.design.backend.service;

import com.design.backend.entity.SysRoleMenu;
import com.design.backend.repository.SysRoleMenuRepository;
import jakarta.persistence.criteria.Predicate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class SysRoleMenuService {

    @Autowired
    private SysRoleMenuRepository sysRoleMenuRepository;

    public Page<SysRoleMenu> page(int pageNum, int pageSize, Long roleId) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<SysRoleMenu> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (roleId != null) {
                list.add(cb.equal(root.get("roleId"), roleId));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return sysRoleMenuRepository.findAll(spec, pageable);
    }

    public List<SysRoleMenu> listByRoleId(Long roleId) {
        return sysRoleMenuRepository.findAll((root, query, cb) ->
                cb.equal(root.get("roleId"), roleId));
    }

    public SysRoleMenu getById(Long id) {
        return sysRoleMenuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("角色菜单关联不存在"));
    }

    public SysRoleMenu add(SysRoleMenu roleMenu) {
        roleMenu.setId(null);
        roleMenu.setCreateTime(LocalDateTime.now());
        return sysRoleMenuRepository.save(roleMenu);
    }

    public void delete(Long id) {
        sysRoleMenuRepository.deleteById(id);
    }

    /** 给角色重新分配菜单：先删旧关联，再批量新增 */
    public void assignMenus(Long roleId, List<Long> menuIds) {
        List<SysRoleMenu> old = listByRoleId(roleId);
        sysRoleMenuRepository.deleteAll(old);
        for (Long menuId : menuIds) {
            SysRoleMenu rm = new SysRoleMenu(null, roleId, menuId, LocalDateTime.now());
            sysRoleMenuRepository.save(rm);
        }
    }
}