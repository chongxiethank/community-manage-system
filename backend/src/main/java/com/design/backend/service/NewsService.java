package com.design.backend.service;

import com.design.backend.entity.News;
import com.design.backend.repository.NewsRepository;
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
public class NewsService {

    @Autowired
    private NewsRepository newsRepository;

    public Page<News> page(int pageNum, int pageSize, Integer status, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<News> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (status != null) {
                list.add(cb.equal(root.get("status"), status));
            }
            if (keyword != null && !keyword.isBlank()) {
                Predicate p1 = cb.like(root.get("title"), "%" + keyword + "%");
                Predicate p2 = cb.like(root.get("newsType"), "%" + keyword + "%");
                Predicate p3 = cb.like(root.get("author"), "%" + keyword + "%");
                list.add(cb.or(p1, p2, p3));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return newsRepository.findAll(spec, pageable);
    }

    public News getById(Long id) {
        return newsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("资讯不存在"));
    }

    public News add(News news) {
        news.setId(null);
        news.setCreateTime(LocalDateTime.now());
        news.setUpdateTime(LocalDateTime.now());
        return newsRepository.save(news);
    }

    public News update(News news) {
        News exist = getById(news.getId());
        BeanUtils.copyProperties(news, exist, "id", "createTime");
        exist.setUpdateTime(LocalDateTime.now());
        return newsRepository.save(exist);
    }

    public void delete(Long id) {
        newsRepository.deleteById(id);
    }
}