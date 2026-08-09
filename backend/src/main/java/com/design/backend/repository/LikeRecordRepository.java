package com.design.backend.repository;

import com.design.backend.entity.LikeRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface LikeRecordRepository extends JpaRepository<LikeRecord, Long>, JpaSpecificationExecutor<LikeRecord> {
}