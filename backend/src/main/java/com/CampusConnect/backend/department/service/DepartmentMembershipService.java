package com.CampusConnect.backend.department.service;

import com.CampusConnect.backend.department.dto.*;
import java.util.List;

public interface DepartmentMembershipService {
    List<DepartmentMembershipResponse> findAll();

    DepartmentMembershipResponse findById(Long id);

    DepartmentMembershipResponse create(DepartmentMembershipRequest request);

    DepartmentMembershipResponse update(Long id, DepartmentMembershipRequest request);

    void delete(Long id);
}
