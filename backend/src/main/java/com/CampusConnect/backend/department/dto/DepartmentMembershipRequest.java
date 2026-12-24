package com.CampusConnect.backend.department.dto;

import jakarta.validation.constraints.NotNull;

public record DepartmentMembershipRequest(
        @NotNull Long userId, @NotNull Long departmentId) {}
