package com.CampusConnect.backend.issue.repository;

import com.CampusConnect.backend.issue.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CatagoryRepository extends JpaRepository<Category, Long> {
}