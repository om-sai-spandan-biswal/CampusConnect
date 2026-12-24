package com.CampusConnect.backend.user.service;

import com.CampusConnect.backend.user.dto.UserCreateRequest;
import com.CampusConnect.backend.user.dto.UserResponse;
import com.CampusConnect.backend.user.dto.UserUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    UserResponse create(UserCreateRequest request);

    UserResponse findById(Long id);

    Page<UserResponse> findAll(Pageable pageable);

    UserResponse update(Long id, UserUpdateRequest request);

    void delete(Long id);
}
