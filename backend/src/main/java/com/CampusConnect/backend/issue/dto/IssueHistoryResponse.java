package com.CampusConnect.backend.issue.dto;

import com.CampusConnect.backend.issue.enums.IssueStatus;
import java.time.Instant;

public record IssueHistoryResponse(
        Long id,
        Long issueId,
        IssueStatus previousStatus,
        IssueStatus newStatus,
        Long changedById,
        String remarks,
        Instant createdAt) {}
