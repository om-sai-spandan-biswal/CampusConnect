package com.CampusConnect.backend.department.service.impl;

import com.CampusConnect.backend.department.dto.DepartmentRequest;
import com.CampusConnect.backend.department.dto.DepartmentResponse;
import com.CampusConnect.backend.department.entity.Department;
import com.CampusConnect.backend.department.repository.DepartmentRepository;
import com.CampusConnect.backend.department.service.DepartmentService;
import com.CampusConnect.backend.shared.exceptions.ResourceNotFoundException;
import com.CampusConnect.backend.user.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository, UserRepository userRepository) {
        this.departmentRepository = departmentRepository;
        this.userRepository = userRepository;
    }

    @Override
    public DepartmentResponse create(DepartmentRequest request) {
        return toResponse(departmentRepository.save(toEntity(new Department(), request)));
    }

    @Override
    public DepartmentResponse findById(Long id) {
        return toResponse(getDepartment(id));
    }

    @Override
    public Page<DepartmentResponse> findAll(Pageable pageable) {
        return departmentRepository.findAll(pageable).map(this::toResponse);
    }

    @Override
    public DepartmentResponse update(Long id, DepartmentRequest request) {
        return toResponse(departmentRepository.save(toEntity(getDepartment(id), request)));
    }

    @Override
    public void delete(Long id) {
        departmentRepository.delete(getDepartment(id));
    }

    private Department getDepartment(Long id) {
        return departmentRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found: " + id));
    }

    private Department toEntity(Department department, DepartmentRequest request) {
        department.setName(request.name());
        department.setDescription(request.description());
        department.setActive(request.active() == null || request.active());
        department.setDepartmentHead(
                request.departmentHeadId() == null
                        ? null
                        : userRepository
                                .findById(request.departmentHeadId())
                                .orElseThrow(() -> new ResourceNotFoundException(
                                        "User not found: " + request.departmentHeadId())));
        return department;
    }

    private DepartmentResponse toResponse(Department department) {
        return new DepartmentResponse(
                department.getId(),
                department.getName(),
                department.getDescription(),
                department.getDepartmentHead() == null
                        ? null
                        : department.getDepartmentHead().getId(),
                department.isActive());
    }
}
