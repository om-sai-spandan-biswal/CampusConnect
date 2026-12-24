package com.CampusConnect.backend.communication.dto;

import com.CampusConnect.backend.communication.enums.CommentVisibility;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CommentRequest(
        @NotNull Long issueId,
        @NotNull Long userId,
        @NotBlank String content,
        @NotNull CommentVisibility visibility) {}
