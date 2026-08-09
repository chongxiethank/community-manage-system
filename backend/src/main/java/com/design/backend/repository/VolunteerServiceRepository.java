package com.design.backend.repository;

import com.design.backend.entity.VolunteerService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface VolunteerServiceRepository extends JpaRepository<VolunteerService, Long>, JpaSpecificationExecutor<VolunteerService> {
}