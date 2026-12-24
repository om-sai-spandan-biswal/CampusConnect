package com.CampusConnect.backend.department.service;

import com.CampusConnect.backend.department.dto.DepartmentRequest;
import com.CampusConnect.backend.department.dto.DepartmentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DepartmentService {
    DepartmentResponse create(DepartmentRequest request);

    DepartmentResponse findById(Long id);

    Page<DepartmentResponse> findAll(Pageable pageable);

    DepartmentResponse update(Long id, DepartmentRequest request);

    void delete(Long id);
}
