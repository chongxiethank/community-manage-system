package com.design.backend.service;

import com.design.backend.entity.VolunteerService;
import com.design.backend.repository.VolunteerServiceRepository;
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
public class VolunteerServiceRecordService {

    @Autowired
    private VolunteerServiceRepository volunteerServiceRepository;

    public Page<VolunteerService> page(int pageNum, int pageSize, Long volunteerId, Long userId, Integer status) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Specification<VolunteerService> spec = (root, query, cb) -> {
            List<Predicate> list = new ArrayList<>();
            if (volunteerId != null) {
                list.add(cb.equal(root.get("volunteerId"), volunteerId));
            }
            if (userId != null) {
                list.add(cb.equal(root.get("userId"), userId));
            }
            if (status != null) {
                list.add(cb.equal(root.get("status"), status));
            }
            return cb.and(list.toArray(new Predicate[0]));
        };
        return volunteerServiceRepository.findAll(spec, pageable);
    }

    public VolunteerService getById(Long id) {
        return volunteerServiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("服务记录不存在"));
    }

    public VolunteerService add(VolunteerService service) {
        service.setId(null);
        service.setCreateTime(LocalDateTime.now());
        service.setUpdateTime(LocalDateTime.now());
        return volunteerServiceRepository.save(service);
    }

    public VolunteerService update(VolunteerService service) {
        VolunteerService exist = getById(service.getId());
        BeanUtils.copyProperties(service, exist, "id", "createTime");
        exist.setUpdateTime(LocalDateTime.now());
        return volunteerServiceRepository.save(exist);
    }

    public void delete(Long id) {
        volunteerServiceRepository.deleteById(id);
    }
}