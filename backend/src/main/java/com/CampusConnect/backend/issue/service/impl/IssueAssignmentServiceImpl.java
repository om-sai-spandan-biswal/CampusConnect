package com.CampusConnect.backend.issue.service.impl;

import com.CampusConnect.backend.issue.dto.IssueAssignmentRequest;
import com.CampusConnect.backend.issue.dto.IssueAssignmentResponse;
import com.CampusConnect.backend.issue.entity.IssueAssignment;
import com.CampusConnect.backend.issue.repository.IssueAssignmentRepository;
import com.CampusConnect.backend.issue.repository.IssueRepository;
import com.CampusConnect.backend.issue.service.IssueAssignmentService;
import com.CampusConnect.backend.shared.exceptions.ResourceNotFoundException;
import com.CampusConnect.backend.user.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class IssueAssignmentServiceImpl implements IssueAssignmentService {
    private final IssueAssignmentRepository repository;
    private final IssueRepository issueRepository;
    private final UserRepository userRepository;

    public IssueAssignmentServiceImpl(
            IssueAssignmentRepository repository, IssueRepository issueRepository, UserRepository userRepository) {
        this.repository = repository;
        this.issueRepository = issueRepository;
        this.userRepository = userRepository;
    }

    public List<IssueAssignmentResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public IssueAssignmentResponse findById(Long id) {
        return toResponse(get(id));
    }

    public IssueAssignmentResponse create(IssueAssignmentRequest request) {
        return toResponse(repository.save(apply(new IssueAssignment(), request)));
    }

    public IssueAssignmentResponse update(Long id, IssueAssignmentRequest request) {
        return toResponse(repository.save(apply(get(id), request)));
    }

    public void delete(Long id) {
        repository.delete(get(id));
    }

    private IssueAssignment apply(IssueAssignment a, IssueAssignmentRequest request) {
        a.setIssue(issueRepository
                .findById(request.issueId())
                .orElseThrow(() -> new ResourceNotFoundException("Issue not found: " + request.issueId())));
        a.setAssignedTo(userRepository
                .findById(request.assignedToId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Assigned user not found: " + request.assignedToId())));
        a.setAssignedBy(userRepository
                .findById(request.assignedById())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Assigning user not found: " + request.assignedById())));
        a.setAssignmentReason(request.assignmentReason());
        return a;
    }

    private IssueAssignment get(Long id) {
        return repository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Issue assignment not found: " + id));
    }

    private IssueAssignmentResponse toResponse(IssueAssignment a) {
        return new IssueAssignmentResponse(
                a.getId(),
                a.getIssue().getId(),
                a.getAssignedTo().getId(),
                a.getAssignedBy().getId(),
                a.getAssignedAt(),
                a.getUnassignedAt(),
                a.getAssignmentReason());
    }
}
