package com.CampusConnect.backend.communication.dto;

import com.CampusConnect.backend.communication.enums.CommentVisibility;
import java.time.Instant;

public record CommentResponse(
        Long id, Long issueId, Long userId, String content, CommentVisibility visibility, Instant createdAt) {}
