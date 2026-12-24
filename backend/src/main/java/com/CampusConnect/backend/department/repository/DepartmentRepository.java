package com.CampusConnect.backend.department.repository;

import com.CampusConnect.backend.department.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {}
