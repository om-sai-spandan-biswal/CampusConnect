package com.CampusConnect.backend.attachment.repository;

import com.CampusConnect.backend.attachment.entity.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AttachmentRepository extends JpaRepository<Attachment, Long> {
}
