package com.CampusConnect.backend.issue.service.impl;

import com.CampusConnect.backend.issue.dto.IssueHistoryRequest;
import com.CampusConnect.backend.issue.dto.IssueHistoryResponse;
import com.CampusConnect.backend.issue.entity.IssueHistory;
import com.CampusConnect.backend.issue.repository.IssueHistoryRepository;
import com.CampusConnect.backend.issue.repository.IssueRepository;
import com.CampusConnect.backend.issue.service.IssueHistoryService;
import com.CampusConnect.backend.shared.exceptions.ResourceNotFoundException;
import com.CampusConnect.backend.user.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class IssueHistoryServiceImpl implements IssueHistoryService {
    private final IssueHistoryRepository repository;
    private final IssueRepository issueRepository;
    private final UserRepository userRepository;

    public IssueHistoryServiceImpl(
            IssueHistoryRepository repository, IssueRepository issueRepository, UserRepository userRepository) {
        this.repository = repository;
        this.issueRepository = issueRepository;
        this.userRepository = userRepository;
    }

    public List<IssueHistoryResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public IssueHistoryResponse findById(Long id) {
        return toResponse(get(id));
    }

    public IssueHistoryResponse create(IssueHistoryRequest request) {
        return toResponse(repository.save(apply(new IssueHistory(), request)));
    }

    public IssueHistoryResponse update(Long id, IssueHistoryRequest request) {
        return toResponse(repository.save(apply(get(id), request)));
    }

    public void delete(Long id) {
        repository.delete(get(id));
    }

    private IssueHistory apply(IssueHistory h, IssueHistoryRequest request) {
        h.setIssue(issueRepository
                .findById(request.issueId())
                .orElseThrow(() -> new ResourceNotFoundException("Issue not found: " + request.issueId())));
        h.setPreviousStatus(request.previousStatus());
        h.setNewStatus(request.newStatus());
        h.setChangedBy(userRepository
                .findById(request.changedById())
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + request.changedById())));
        h.setRemarks(request.remarks());
        return h;
    }

    private IssueHistory get(Long id) {
        return repository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Issue history not found: " + id));
    }

    private IssueHistoryResponse toResponse(IssueHistory h) {
        return new IssueHistoryResponse(
                h.getId(),
                h.getIssue().getId(),
                h.getPreviousStatus(),
                h.getNewStatus(),
                h.getChangedBy().getId(),
                h.getRemarks(),
                h.getCreatedAt());
    }
}
