package com.design.backend.service;

import com.design.backend.entity.Complaint;
import com.design.backend.repository.ComplaintRepository;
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
public class ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    public Page<Complaint> page(int pageNum, int pageSize, Integer status, String keyword) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<Complaint> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            list.add(cb.equal(root.get("deleted"), 0));
            if (status != null) {
                list.add(cb.equal(root.get("status"), status));
            }
            if (keyword != null && !keyword.isBlank()) {
                Predicate p1 = cb.like(root.get("title"), "%" + keyword + "%");
                Predicate p2 = cb.like(root.get("category"), "%" + keyword + "%");
                list.add(cb.or(p1, p2));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return complaintRepository.findAll(spec, pageable);
    }

    public Complaint getById(Long id) {
        return complaintRepository.findById(id)
                .filter(c -> c.getDeleted() == null || c.getDeleted() == 0)
                .orElseThrow(() -> new RuntimeException("投诉不存在"));
    }

    public Complaint add(Complaint complaint) {
        complaint.setId(null);
        complaint.setDeleted(0);
        complaint.setCreateTime(LocalDateTime.now());
        complaint.setUpdateTime(LocalDateTime.now());
        return complaintRepository.save(complaint);
    }

    public Complaint update(Complaint complaint) {
        Complaint exist = getById(complaint.getId());
        BeanUtils.copyProperties(complaint, exist, "id", "createTime", "deleted");
        exist.setUpdateTime(LocalDateTime.now());
        return complaintRepository.save(exist);
    }

    public void delete(Long id) {
        Complaint exist = getById(id);
        exist.setDeleted(1);
        exist.setUpdateTime(LocalDateTime.now());
        complaintRepository.save(exist);
    }
}