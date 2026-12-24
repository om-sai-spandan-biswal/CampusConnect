package com.CampusConnect.backend.issue.service;

import com.CampusConnect.backend.issue.dto.*;
import java.util.List;

public interface IssueHistoryService {
    List<IssueHistoryResponse> findAll();

    IssueHistoryResponse findById(Long id);

    IssueHistoryResponse create(IssueHistoryRequest request);

    IssueHistoryResponse update(Long id, IssueHistoryRequest request);

    void delete(Long id);
}
