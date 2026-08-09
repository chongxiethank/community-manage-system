package com.design.backend.service;

import com.design.backend.entity.Artwork;
import com.design.backend.repository.ArtworkRepository;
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
public class ArtworkService {

    @Autowired
    private ArtworkRepository artworkRepository;

    public Page<Artwork> page(int pageNum, int pageSize, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<Artwork> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (keyword != null && !keyword.isBlank()) {
                Predicate p1 = cb.like(root.get("title"), "%" + keyword + "%");
                Predicate p2 = cb.like(root.get("artworkType"), "%" + keyword + "%");
                list.add(cb.or(p1, p2));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return artworkRepository.findAll(spec, pageable);
    }

    public Artwork getById(Long id) {
        return artworkRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("作品不存在"));
    }

    public Artwork add(Artwork artwork) {
        artwork.setId(null);
        artwork.setCreateTime(LocalDateTime.now());
        artwork.setUpdateTime(LocalDateTime.now());
        return artworkRepository.save(artwork);
    }

    public Artwork update(Artwork artwork) {
        Artwork exist = getById(artwork.getId());
        BeanUtils.copyProperties(artwork, exist, "id", "createTime");
        exist.setUpdateTime(LocalDateTime.now());
        return artworkRepository.save(exist);
    }

    public void delete(Long id) {
        artworkRepository.deleteById(id);
    }
}