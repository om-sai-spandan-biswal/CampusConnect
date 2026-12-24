package com.CampusConnect.backend.issue.repository;

import com.CampusConnect.backend.issue.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IssueRepository extends JpaRepository<Issue, Long> {}
