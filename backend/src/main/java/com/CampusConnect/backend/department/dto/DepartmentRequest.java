package com.CampusConnect.backend.department.dto;

import jakarta.validation.constraints.NotBlank;

public record DepartmentRequest(@NotBlank String name, String description, Long departmentHeadId, Boolean active) {}
