package com.design.backend.repository;

import com.design.backend.entity.WelfareReceive;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface WelfareReceiveRepository extends JpaRepository<WelfareReceive, Long>, JpaSpecificationExecutor<WelfareReceive> {
}