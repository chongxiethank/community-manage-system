package com.design.backend.service;

import com.design.backend.entity.Comment;
import com.design.backend.repository.CommentRepository;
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
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;

    public Page<Comment> page(int pageNum, int pageSize, String targetType, Long targetId, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<Comment> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (targetType != null && !targetType.isBlank()) {
                list.add(cb.equal(root.get("targetType"), targetType));
            }
            if (targetId != null) {
                list.add(cb.equal(root.get("targetId"), targetId));
            }
            if (keyword != null && !keyword.isBlank()) {
                list.add(cb.like(root.get("content"), "%" + keyword + "%"));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return commentRepository.findAll(spec, pageable);
    }

    public Comment getById(Long id) {
        return commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("评论不存在"));
    }

    public Comment add(Comment comment) {
        comment.setId(null);
        comment.setCreateTime(LocalDateTime.now());
        return commentRepository.save(comment);
    }

    public Comment update(Comment comment) {
        Comment exist = getById(comment.getId());
        BeanUtils.copyProperties(comment, exist, "id", "createTime");
        return commentRepository.save(exist);
    }

    public void delete(Long id) {
        commentRepository.deleteById(id);
    }
}