package com.CampusConnect.backend.issue.dto;

import jakarta.validation.constraints.NotNull;

public record IssueAssignmentRequest(
        @NotNull Long issueId,
        @NotNull Long assignedToId,
        @NotNull Long assignedById,
        String assignmentReason) {}
