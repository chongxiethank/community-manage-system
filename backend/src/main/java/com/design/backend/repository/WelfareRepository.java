package com.design.backend.repository;

import com.design.backend.entity.Welfare;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface WelfareRepository extends JpaRepository<Welfare, Long>, JpaSpecificationExecutor<Welfare> {
}