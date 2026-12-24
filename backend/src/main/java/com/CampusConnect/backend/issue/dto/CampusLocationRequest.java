package com.CampusConnect.backend.issue.dto;

import jakarta.validation.constraints.NotBlank;

public record CampusLocationRequest(@NotBlank String name, String description, boolean active) {}
