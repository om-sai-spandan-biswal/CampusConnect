package com.CampusConnect.backend.communication.service;

import com.CampusConnect.backend.communication.dto.*;
import java.util.List;

public interface CommentService {
    List<CommentResponse> findAll();

    CommentResponse findById(Long id);

    CommentResponse create(CommentRequest request);

    CommentResponse update(Long id, CommentRequest request);

    void delete(Long id);
}
