package com.CampusConnect.backend.issue.repository;

import com.CampusConnect.backend.issue.entity.IssueHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IssueHistoryRepository extends JpaRepository<IssueHistory, Long> {}
