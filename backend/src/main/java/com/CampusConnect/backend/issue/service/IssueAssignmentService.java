package com.CampusConnect.backend.issue.service;

import com.CampusConnect.backend.issue.dto.*;
import java.util.List;

public interface IssueAssignmentService {
    List<IssueAssignmentResponse> findAll();

    IssueAssignmentResponse findById(Long id);

    IssueAssignmentResponse create(IssueAssignmentRequest request);

    IssueAssignmentResponse update(Long id, IssueAssignmentRequest request);

    void delete(Long id);
}
