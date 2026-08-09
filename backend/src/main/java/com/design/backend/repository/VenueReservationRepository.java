package com.design.backend.repository;

import com.design.backend.entity.VenueReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface VenueReservationRepository extends JpaRepository<VenueReservation, Long>, JpaSpecificationExecutor<VenueReservation> {
}