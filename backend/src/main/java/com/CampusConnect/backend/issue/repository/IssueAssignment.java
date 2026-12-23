package com.CampusConnect.backend.issue.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IssueAssignment extends JpaRepository<com.CampusConnect.backend.issue.entity.IssueAssignment, Long> {
}