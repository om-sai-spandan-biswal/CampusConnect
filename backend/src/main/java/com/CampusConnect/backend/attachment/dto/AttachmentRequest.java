package com.CampusConnect.backend.attachment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AttachmentRequest(
        @NotNull Long issueId,
        @NotNull Long uploadedById,
        @NotBlank String storageKey,
        @NotBlank String originalFilename,
        @NotBlank String contentType,
        @NotNull Long fileSize) {}
