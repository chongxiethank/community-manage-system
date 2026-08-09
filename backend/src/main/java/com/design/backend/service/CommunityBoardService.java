package com.design.backend.service;

import com.design.backend.entity.CommunityBoard;
import com.design.backend.repository.CommunityBoardRepository;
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
public class CommunityBoardService {

    @Autowired
    private CommunityBoardRepository communityBoardRepository;

    public Page<CommunityBoard> page(int pageNum, int pageSize, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<CommunityBoard> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (keyword != null && !keyword.isBlank()) {
                Predicate p1 = cb.like(root.get("name"), "%" + keyword + "%");
                Predicate p2 = cb.like(root.get("category"), "%" + keyword + "%");
                list.add(cb.or(p1, p2));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return communityBoardRepository.findAll(spec, pageable);
    }

    public CommunityBoard getById(Long id) {
        return communityBoardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("贴吧不存在"));
    }

    public CommunityBoard add(CommunityBoard board) {
        board.setId(null);
        board.setCreateTime(LocalDateTime.now());
        board.setUpdateTime(LocalDateTime.now());
        return communityBoardRepository.save(board);
    }

    public CommunityBoard update(CommunityBoard board) {
        CommunityBoard exist = getById(board.getId());
        BeanUtils.copyProperties(board, exist, "id", "createTime");
        exist.setUpdateTime(LocalDateTime.now());
        return communityBoardRepository.save(exist);
    }

    public void delete(Long id) {
        communityBoardRepository.deleteById(id);
    }
}