package com.CampusConnect.backend.user.service.impl;

import com.CampusConnect.backend.shared.exceptions.ResourceNotFoundException;
import com.CampusConnect.backend.user.dto.RoleRequest;
import com.CampusConnect.backend.user.dto.RoleResponse;
import com.CampusConnect.backend.user.entity.Role;
import com.CampusConnect.backend.user.repository.RoleRepository;
import com.CampusConnect.backend.user.service.RoleService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl implements RoleService {
    private final RoleRepository repository;

    public RoleServiceImpl(RoleRepository repository) {
        this.repository = repository;
    }

    public List<RoleResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public RoleResponse findById(Long id) {
        return toResponse(get(id));
    }

    public RoleResponse create(RoleRequest request) {
        Role role = new Role();
        role.setName(request.name());
        return toResponse(repository.save(role));
    }

    public RoleResponse update(Long id, RoleRequest request) {
        Role role = get(id);
        role.setName(request.name());
        return toResponse(repository.save(role));
    }

    public void delete(Long id) {
        repository.delete(get(id));
    }

    private Role get(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Role not found: " + id));
    }

    private RoleResponse toResponse(Role role) {
        return new RoleResponse(role.getId(), role.getName());
    }
}
