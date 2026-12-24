package com.CampusConnect.backend.issue.controller;

import com.CampusConnect.backend.issue.dto.IssueAssignmentRequest;
import com.CampusConnect.backend.issue.dto.IssueAssignmentResponse;
import com.CampusConnect.backend.issue.service.IssueAssignmentService;
import com.CampusConnect.backend.shared.advice.ApiResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/issue-assignments")
public class IssueAssignmentController {
    private final IssueAssignmentService service;

    public IssueAssignmentController(IssueAssignmentService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<IssueAssignmentResponse>>> findAll() {
        return ResponseEntity.ok(new ApiResponse<>(service.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<IssueAssignmentResponse>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse<>(service.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<IssueAssignmentResponse>> create(
            @Valid @RequestBody IssueAssignmentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(service.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<IssueAssignmentResponse>> update(
            @PathVariable Long id, @Valid @RequestBody IssueAssignmentRequest request) {
        return ResponseEntity.ok(new ApiResponse<>(service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
