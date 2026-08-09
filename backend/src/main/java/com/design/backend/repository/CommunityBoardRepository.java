package com.design.backend.repository;

import com.design.backend.entity.CommunityBoard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CommunityBoardRepository extends JpaRepository<CommunityBoard, Long>, JpaSpecificationExecutor<CommunityBoard> {
}