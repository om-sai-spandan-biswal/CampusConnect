package com.CampusConnect.backend.issue.repository;

import com.CampusConnect.backend.issue.entity.CampusLocation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CampusLocationRepository extends JpaRepository<CampusLocation, Long> {
}