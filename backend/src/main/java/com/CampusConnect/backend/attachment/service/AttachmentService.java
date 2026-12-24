package com.CampusConnect.backend.attachment.service;

import com.CampusConnect.backend.attachment.dto.*;
import java.util.List;

public interface AttachmentService {
    List<AttachmentResponse> findAll();

    AttachmentResponse findById(Long id);

    AttachmentResponse create(AttachmentRequest request);

    AttachmentResponse update(Long id, AttachmentRequest request);

    void delete(Long id);
}
