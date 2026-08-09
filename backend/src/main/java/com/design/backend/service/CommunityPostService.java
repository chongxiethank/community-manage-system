package com.design.backend.service;

import com.design.backend.entity.CommunityPost;
import com.design.backend.repository.CommunityPostRepository;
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
public class CommunityPostService {

    @Autowired
    private CommunityPostRepository communityPostRepository;

    public Page<CommunityPost> page(int pageNum, int pageSize, Long boardId, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<CommunityPost> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (boardId != null) {
                list.add(cb.equal(root.get("boardId"), boardId));
            }
            if (keyword != null && !keyword.isBlank()) {
                list.add(cb.like(root.get("title"), "%" + keyword + "%"));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return communityPostRepository.findAll(spec, pageable);
    }

    public CommunityPost getById(Long id) {
        return communityPostRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("帖子不存在"));
    }

    public CommunityPost add(CommunityPost post) {
        post.setId(null);
        post.setCreateTime(LocalDateTime.now());
        post.setUpdateTime(LocalDateTime.now());
        return communityPostRepository.save(post);
    }

    public CommunityPost update(CommunityPost post) {
        CommunityPost exist = getById(post.getId());
        BeanUtils.copyProperties(post, exist, "id", "createTime");
        exist.setUpdateTime(LocalDateTime.now());
        return communityPostRepository.save(exist);
    }

    public void delete(Long id) {
        communityPostRepository.deleteById(id);
    }
}