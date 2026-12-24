package com.CampusConnect.backend.issue.dto;

import com.CampusConnect.backend.issue.enums.IssuePriority;
import com.CampusConnect.backend.issue.enums.IssueStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record IssueRequest(
        @NotBlank String title,
        @NotBlank String description,
        @NotNull IssuePriority priority,
        IssueStatus status,
        @NotNull Long reporterId,
        @NotNull Long departmentId,
        @NotNull Long categoryId,
        @NotNull Long locationId) {}
