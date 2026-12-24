package com.CampusConnect.backend.issue.dto;

import com.CampusConnect.backend.issue.enums.IssuePriority;
import com.CampusConnect.backend.issue.enums.IssueStatus;
import java.time.Instant;

public record IssueResponse(
        Long id,
        String trackingId,
        String title,
        String description,
        IssuePriority priority,
        IssueStatus status,
        Long reporterId,
        Long departmentId,
        Long categoryId,
        Long locationId,
        Instant createdAt,
        Instant updatedAt,
        Instant resolvedAt,
        Instant closedAt) {}
