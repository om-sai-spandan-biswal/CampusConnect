package com.CampusConnect.backend.user.service.impl;

import com.CampusConnect.backend.shared.exceptions.ConflictException;
import com.CampusConnect.backend.shared.exceptions.ResourceNotFoundException;
import com.CampusConnect.backend.user.dto.*;
import com.CampusConnect.backend.user.entity.*;
import com.CampusConnect.backend.user.enums.AccountStatus;
import com.CampusConnect.backend.user.repository.*;
import com.CampusConnect.backend.user.service.UserService;
import org.springframework.data.domain.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public UserResponse create(UserCreateRequest r) {
        if (userRepository.existsByEmail(r.email()))
            throw new ConflictException("Email is already in use: " + r.email());
        User u = new User();
        u.setName(r.name());
        u.setEmail(r.email());
        u.setPasswordHash(passwordEncoder.encode(r.password()));
        u.setRole(defaultRole());
        u.setAccountStatus(AccountStatus.ACTIVE);
        return toResponse(userRepository.save(u));
    }

    @Override
    public UserResponse findById(Long id) {
        return toResponse(getUser(id));
    }

    @Override
    public Page<UserResponse> findAll(Pageable pageable) {
        return userRepository.findAll(pageable).map(this::toResponse);
    }

    @Override
    public UserResponse update(Long id, UserUpdateRequest r) {
        User u = getUser(id);
        if (userRepository.existsByEmailAndIdNot(r.email(), id))
            throw new ConflictException("Email is already in use: " + r.email());
        u.setName(r.name());
        u.setEmail(r.email());
        if (r.password() != null && !r.password().isBlank()) u.setPasswordHash(passwordEncoder.encode(r.password()));
        return toResponse(userRepository.save(u));
    }

    @Override
    public void delete(Long id) {
        userRepository.delete(getUser(id));
    }

    private User getUser(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
    }

    private Role defaultRole() {
        return roleRepository
                .findByName("USER")
                .orElseThrow(() -> new ResourceNotFoundException("Default USER role not found"));
    }

    private UserResponse toResponse(User u) {
        return new UserResponse(
                u.getId(),
                u.getName(),
                u.getEmail(),
                u.getRole().getId(),
                u.getAccountStatus(),
                u.getCreatedAt(),
                u.getUpdatedAt());
    }
}
