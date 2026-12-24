package com.CampusConnect.backend.communication.service.impl;

import com.CampusConnect.backend.communication.dto.CommentRequest;
import com.CampusConnect.backend.communication.dto.CommentResponse;
import com.CampusConnect.backend.communication.entity.Comment;
import com.CampusConnect.backend.communication.repository.CommentRepository;
import com.CampusConnect.backend.communication.service.CommentService;
import com.CampusConnect.backend.issue.repository.IssueRepository;
import com.CampusConnect.backend.shared.exceptions.ResourceNotFoundException;
import com.CampusConnect.backend.user.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CommentServiceImpl implements CommentService {
    private final CommentRepository repository;
    private final IssueRepository issueRepository;
    private final UserRepository userRepository;

    public CommentServiceImpl(
            CommentRepository repository, IssueRepository issueRepository, UserRepository userRepository) {
        this.repository = repository;
        this.issueRepository = issueRepository;
        this.userRepository = userRepository;
    }

    public List<CommentResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public CommentResponse findById(Long id) {
        return toResponse(get(id));
    }

    public CommentResponse create(CommentRequest request) {
        return toResponse(repository.save(apply(new Comment(), request)));
    }

    public CommentResponse update(Long id, CommentRequest request) {
        return toResponse(repository.save(apply(get(id), request)));
    }

    public void delete(Long id) {
        repository.delete(get(id));
    }

    private Comment apply(Comment comment, CommentRequest request) {
        comment.setIssue(issueRepository
                .findById(request.issueId())
                .orElseThrow(() -> new ResourceNotFoundException("Issue not found: " + request.issueId())));
        comment.setUser(userRepository
                .findById(request.userId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + request.userId())));
        comment.setContent(request.content());
        comment.setVisibility(request.visibility());
        return comment;
    }

    private Comment get(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Comment not found: " + id));
    }

    private CommentResponse toResponse(Comment c) {
        return new CommentResponse(
                c.getId(),
                c.getIssue().getId(),
                c.getUser().getId(),
                c.getContent(),
                c.getVisibility(),
                c.getCreatedAt());
    }
}
