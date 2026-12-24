package com.CampusConnect.backend.user.controller;

import com.CampusConnect.backend.shared.advice.ApiResponse;
import com.CampusConnect.backend.user.dto.*;
import com.CampusConnect.backend.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> create(@Valid @RequestBody UserCreateRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(service.create(r)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse<>(service.findById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<UserResponse>>> findAll(Pageable pageable) {
        return ResponseEntity.ok(new ApiResponse<>(service.findAll(pageable)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> update(
            @PathVariable Long id, @Valid @RequestBody UserUpdateRequest r) {
        return ResponseEntity.ok(new ApiResponse<>(service.update(id, r)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
