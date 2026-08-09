package com.design.backend.repository;

import com.design.backend.entity.ActivityReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ActivityReviewRepository extends JpaRepository<ActivityReview, Long>, JpaSpecificationExecutor<ActivityReview> {
}