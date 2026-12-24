package com.CampusConnect.backend.issue.controller;

import com.CampusConnect.backend.issue.dto.IssueHistoryRequest;
import com.CampusConnect.backend.issue.dto.IssueHistoryResponse;
import com.CampusConnect.backend.issue.service.IssueHistoryService;
import com.CampusConnect.backend.shared.advice.ApiResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/issue-history")
public class IssueHistoryController {
    private final IssueHistoryService service;

    public IssueHistoryController(IssueHistoryService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<IssueHistoryResponse>>> findAll() {
        return ResponseEntity.ok(new ApiResponse<>(service.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<IssueHistoryResponse>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse<>(service.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<IssueHistoryResponse>> create(@Valid @RequestBody IssueHistoryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(service.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<IssueHistoryResponse>> update(
            @PathVariable Long id, @Valid @RequestBody IssueHistoryRequest request) {
        return ResponseEntity.ok(new ApiResponse<>(service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
