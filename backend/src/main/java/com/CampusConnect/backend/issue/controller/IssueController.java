package com.CampusConnect.backend.issue.controller;

import com.CampusConnect.backend.issue.dto.IssueRequest;
import com.CampusConnect.backend.issue.dto.IssueResponse;
import com.CampusConnect.backend.issue.service.IssueService;
import com.CampusConnect.backend.shared.advice.ApiResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/issues")
public class IssueController {
    private final IssueService service;

    public IssueController(IssueService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<IssueResponse>>> findAll() {
        return ResponseEntity.ok(new ApiResponse<>(service.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<IssueResponse>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse<>(service.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<IssueResponse>> create(@Valid @RequestBody IssueRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(service.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<IssueResponse>> update(
            @PathVariable Long id, @Valid @RequestBody IssueRequest request) {
        return ResponseEntity.ok(new ApiResponse<>(service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
