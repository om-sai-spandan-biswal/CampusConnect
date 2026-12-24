package com.CampusConnect.backend.user.service;

import com.CampusConnect.backend.user.dto.*;
import java.util.List;

public interface RoleService {
    List<RoleResponse> findAll();

    RoleResponse findById(Long id);

    RoleResponse create(RoleRequest request);

    RoleResponse update(Long id, RoleRequest request);

    void delete(Long id);
}
