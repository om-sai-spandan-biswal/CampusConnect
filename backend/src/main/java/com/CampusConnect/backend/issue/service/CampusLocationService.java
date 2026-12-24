package com.CampusConnect.backend.issue.service;

import com.CampusConnect.backend.issue.dto.*;
import java.util.List;

public interface CampusLocationService {
    List<CampusLocationResponse> findAll();

    CampusLocationResponse findById(Long id);

    CampusLocationResponse create(CampusLocationRequest request);

    CampusLocationResponse update(Long id, CampusLocationRequest request);

    void delete(Long id);
}
