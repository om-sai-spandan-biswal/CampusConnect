package com.CampusConnect.backend.department.controller;

import com.CampusConnect.backend.department.dto.DepartmentMembershipRequest;
import com.CampusConnect.backend.department.dto.DepartmentMembershipResponse;
import com.CampusConnect.backend.department.service.DepartmentMembershipService;
import com.CampusConnect.backend.shared.advice.ApiResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/department-memberships")
public class DepartmentMembershipController {
    private final DepartmentMembershipService service;

    public DepartmentMembershipController(DepartmentMembershipService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<DepartmentMembershipResponse>>> findAll() {
        return ResponseEntity.ok(new ApiResponse<>(service.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartmentMembershipResponse>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse<>(service.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DepartmentMembershipResponse>> create(
            @Valid @RequestBody DepartmentMembershipRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(service.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartmentMembershipResponse>> update(
            @PathVariable Long id, @Valid @RequestBody DepartmentMembershipRequest request) {
        return ResponseEntity.ok(new ApiResponse<>(service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
