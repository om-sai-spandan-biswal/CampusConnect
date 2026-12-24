package com.CampusConnect.backend.issue.service.impl;

import com.CampusConnect.backend.department.repository.DepartmentRepository;
import com.CampusConnect.backend.issue.dto.IssueRequest;
import com.CampusConnect.backend.issue.dto.IssueResponse;
import com.CampusConnect.backend.issue.entity.Issue;
import com.CampusConnect.backend.issue.enums.IssueStatus;
import com.CampusConnect.backend.issue.repository.CampusLocationRepository;
import com.CampusConnect.backend.issue.repository.CategoryRepository;
import com.CampusConnect.backend.issue.repository.IssueRepository;
import com.CampusConnect.backend.issue.service.IssueService;
import com.CampusConnect.backend.shared.exceptions.ResourceNotFoundException;
import com.CampusConnect.backend.user.repository.UserRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class IssueServiceImpl implements IssueService {
    private final IssueRepository repository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final CategoryRepository categoryRepository;
    private final CampusLocationRepository locationRepository;

    public IssueServiceImpl(
            IssueRepository repository,
            UserRepository userRepository,
            DepartmentRepository departmentRepository,
            CategoryRepository categoryRepository,
            CampusLocationRepository locationRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
        this.categoryRepository = categoryRepository;
        this.locationRepository = locationRepository;
    }

    public List<IssueResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public IssueResponse findById(Long id) {
        return toResponse(get(id));
    }

    public IssueResponse create(IssueRequest request) {
        Issue issue = apply(new Issue(), request);
        issue.setTrackingId("CC-"
                + UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase());
        return toResponse(repository.save(issue));
    }

    public IssueResponse update(Long id, IssueRequest request) {
        return toResponse(repository.save(apply(get(id), request)));
    }

    public void delete(Long id) {
        repository.delete(get(id));
    }

    private Issue apply(Issue issue, IssueRequest request) {
        issue.setTitle(request.title());
        issue.setDescription(request.description());
        issue.setPriority(request.priority());
        issue.setStatus(
                request.status() == null
                        ? (issue.getStatus() == null ? IssueStatus.SUBMITTED : issue.getStatus())
                        : request.status());
        issue.setReporter(userRepository
                .findById(request.reporterId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + request.reporterId())));
        issue.setDepartment(departmentRepository
                .findById(request.departmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found: " + request.departmentId())));
        issue.setCategory(categoryRepository
                .findById(request.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + request.categoryId())));
        issue.setLocation(locationRepository
                .findById(request.locationId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Campus location not found: " + request.locationId())));
        return issue;
    }

    private Issue get(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Issue not found: " + id));
    }

    private IssueResponse toResponse(Issue i) {
        return new IssueResponse(
                i.getId(),
                i.getTrackingId(),
                i.getTitle(),
                i.getDescription(),
                i.getPriority(),
                i.getStatus(),
                i.getReporter().getId(),
                i.getDepartment().getId(),
                i.getCategory().getId(),
                i.getLocation().getId(),
                i.getCreatedAt(),
                i.getUpdatedAt(),
                i.getResolvedAt(),
                i.getClosedAt());
    }
}
