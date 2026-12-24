package com.CampusConnect.backend.user.dto;

import com.CampusConnect.backend.user.enums.AccountStatus;
import java.time.Instant;

public record UserResponse(
        Long id,
        String name,
        String email,
        Long roleId,
        AccountStatus accountStatus,
        Instant createdAt,
        Instant updatedAt) {}
