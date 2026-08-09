package com.design.backend.repository;

import com.design.backend.entity.FeeRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface FeeRecordRepository extends JpaRepository<FeeRecord, Long>, JpaSpecificationExecutor<FeeRecord> {
}