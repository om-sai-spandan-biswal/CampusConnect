package com.CampusConnect.backend.department.dto;

public record DepartmentResponse(Long id, String name, String description, Long departmentHeadId, boolean active) {}
