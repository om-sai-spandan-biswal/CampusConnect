package com.CampusConnect.backend.attachment.dto;

import java.time.Instant;

public record AttachmentResponse(
        Long id,
        Long issueId,
        Long uploadedById,
        String storageKey,
        String originalFilename,
        String contentType,
        Long fileSize,
        Instant createdAt) {}
