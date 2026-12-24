package com.CampusConnect.backend.issue.service;

import com.CampusConnect.backend.issue.dto.*;
import java.util.List;

public interface IssueService {
    List<IssueResponse> findAll();

    IssueResponse findById(Long id);

    IssueResponse create(IssueRequest request);

    IssueResponse update(Long id, IssueRequest request);

    void delete(Long id);
}
