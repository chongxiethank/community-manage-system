package com.design.backend.repository;

import com.design.backend.entity.PointsExchange;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface PointsExchangeRepository extends JpaRepository<PointsExchange, Long>, JpaSpecificationExecutor<PointsExchange> {
}