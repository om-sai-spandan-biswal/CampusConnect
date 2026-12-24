package com.CampusConnect.backend.issue.dto;

import com.CampusConnect.backend.issue.enums.IssueStatus;
import jakarta.validation.constraints.NotNull;

public record IssueHistoryRequest(
        @NotNull Long issueId,
        IssueStatus previousStatus,
        @NotNull IssueStatus newStatus,
        @NotNull Long changedById,
        String remarks) {}
