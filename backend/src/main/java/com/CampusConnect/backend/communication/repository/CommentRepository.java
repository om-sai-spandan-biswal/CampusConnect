package com.CampusConnect.backend.communication.repository;

import com.CampusConnect.backend.communication.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {
}
