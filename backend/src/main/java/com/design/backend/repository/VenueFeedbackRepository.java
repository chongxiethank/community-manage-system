package com.design.backend.repository;

import com.design.backend.entity.VenueFeedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface VenueFeedbackRepository extends JpaRepository<VenueFeedback, Long>, JpaSpecificationExecutor<VenueFeedback> {
}