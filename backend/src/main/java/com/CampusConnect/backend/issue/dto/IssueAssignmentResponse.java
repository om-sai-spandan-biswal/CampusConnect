package com.CampusConnect.backend.issue.dto;

import java.time.Instant;

public record IssueAssignmentResponse(
        Long id,
        Long issueId,
        Long assignedToId,
        Long assignedById,
        Instant assignedAt,
        Instant unassignedAt,
        String assignmentReason) {}
