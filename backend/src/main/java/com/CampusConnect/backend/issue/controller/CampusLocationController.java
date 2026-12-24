package com.CampusConnect.backend.issue.controller;

import com.CampusConnect.backend.issue.dto.CampusLocationRequest;
import com.CampusConnect.backend.issue.dto.CampusLocationResponse;
import com.CampusConnect.backend.issue.service.CampusLocationService;
import com.CampusConnect.backend.shared.advice.ApiResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/campus-locations")
public class CampusLocationController {
    private final CampusLocationService service;

    public CampusLocationController(CampusLocationService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CampusLocationResponse>>> findAll() {
        return ResponseEntity.ok(new ApiResponse<>(service.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CampusLocationResponse>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse<>(service.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CampusLocationResponse>> create(
            @Valid @RequestBody CampusLocationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(service.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CampusLocationResponse>> update(
            @PathVariable Long id, @Valid @RequestBody CampusLocationRequest request) {
        return ResponseEntity.ok(new ApiResponse<>(service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
