package com.CampusConnect.backend.issue.repository;

import com.CampusConnect.backend.issue.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {}
