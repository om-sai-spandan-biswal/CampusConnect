package com.CampusConnect.backend.department.service.impl;

import com.CampusConnect.backend.department.dto.DepartmentMembershipRequest;
import com.CampusConnect.backend.department.dto.DepartmentMembershipResponse;
import com.CampusConnect.backend.department.entity.DepartmentMembership;
import com.CampusConnect.backend.department.repository.DepartmentMembershipRepository;
import com.CampusConnect.backend.department.repository.DepartmentRepository;
import com.CampusConnect.backend.department.service.DepartmentMembershipService;
import com.CampusConnect.backend.shared.exceptions.ResourceNotFoundException;
import com.CampusConnect.backend.user.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DepartmentMembershipServiceImpl implements DepartmentMembershipService {
    private final DepartmentMembershipRepository repository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;

    public DepartmentMembershipServiceImpl(
            DepartmentMembershipRepository repository,
            UserRepository userRepository,
            DepartmentRepository departmentRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
    }

    public List<DepartmentMembershipResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public DepartmentMembershipResponse findById(Long id) {
        return toResponse(get(id));
    }

    public DepartmentMembershipResponse create(DepartmentMembershipRequest request) {
        return toResponse(repository.save(apply(new DepartmentMembership(), request)));
    }

    public DepartmentMembershipResponse update(Long id, DepartmentMembershipRequest request) {
        return toResponse(repository.save(apply(get(id), request)));
    }

    public void delete(Long id) {
        repository.delete(get(id));
    }

    private DepartmentMembership apply(DepartmentMembership membership, DepartmentMembershipRequest request) {
        membership.setUser(userRepository
                .findById(request.userId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + request.userId())));
        membership.setDepartment(departmentRepository
                .findById(request.departmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found: " + request.departmentId())));
        return membership;
    }

    private DepartmentMembership get(Long id) {
        return repository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department membership not found: " + id));
    }

    private DepartmentMembershipResponse toResponse(DepartmentMembership m) {
        return new DepartmentMembershipResponse(
                m.getId(), m.getUser().getId(), m.getDepartment().getId());
    }
}
