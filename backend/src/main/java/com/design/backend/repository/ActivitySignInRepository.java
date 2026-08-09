package com.design.backend.repository;

import com.design.backend.entity.ActivitySignIn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ActivitySignInRepository extends JpaRepository<ActivitySignIn, Long>, JpaSpecificationExecutor<ActivitySignIn> {
}