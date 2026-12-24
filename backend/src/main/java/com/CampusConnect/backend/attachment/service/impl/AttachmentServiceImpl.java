package com.CampusConnect.backend.attachment.service.impl;

import com.CampusConnect.backend.attachment.dto.AttachmentRequest;
import com.CampusConnect.backend.attachment.dto.AttachmentResponse;
import com.CampusConnect.backend.attachment.entity.Attachment;
import com.CampusConnect.backend.attachment.repository.AttachmentRepository;
import com.CampusConnect.backend.attachment.service.AttachmentService;
import com.CampusConnect.backend.issue.repository.IssueRepository;
import com.CampusConnect.backend.shared.exceptions.ResourceNotFoundException;
import com.CampusConnect.backend.user.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AttachmentServiceImpl implements AttachmentService {
    private final AttachmentRepository repository;
    private final IssueRepository issueRepository;
    private final UserRepository userRepository;

    public AttachmentServiceImpl(
            AttachmentRepository repository, IssueRepository issueRepository, UserRepository userRepository) {
        this.repository = repository;
        this.issueRepository = issueRepository;
        this.userRepository = userRepository;
    }

    public List<AttachmentResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public AttachmentResponse findById(Long id) {
        return toResponse(get(id));
    }

    public AttachmentResponse create(AttachmentRequest request) {
        return toResponse(repository.save(apply(new Attachment(), request)));
    }

    public AttachmentResponse update(Long id, AttachmentRequest request) {
        return toResponse(repository.save(apply(get(id), request)));
    }

    public void delete(Long id) {
        repository.delete(get(id));
    }

    private Attachment apply(Attachment a, AttachmentRequest request) {
        a.setIssue(issueRepository
                .findById(request.issueId())
                .orElseThrow(() -> new ResourceNotFoundException("Issue not found: " + request.issueId())));
        a.setUploadedBy(userRepository
                .findById(request.uploadedById())
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + request.uploadedById())));
        a.setStorageKey(request.storageKey());
        a.setOriginalFilename(request.originalFilename());
        a.setContentType(request.contentType());
        a.setFileSize(request.fileSize());
        return a;
    }

    private Attachment get(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Attachment not found: " + id));
    }

    private AttachmentResponse toResponse(Attachment a) {
        return new AttachmentResponse(
                a.getId(),
                a.getIssue().getId(),
                a.getUploadedBy().getId(),
                a.getStorageKey(),
                a.getOriginalFilename(),
                a.getContentType(),
                a.getFileSize(),
                a.getCreatedAt());
    }
}
