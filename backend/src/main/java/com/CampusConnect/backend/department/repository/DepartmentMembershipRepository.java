package com.CampusConnect.backend.department.repository;

import com.CampusConnect.backend.department.entity.DepartmentMembership;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentMembershipRepository extends JpaRepository<DepartmentMembership, Long> {}
