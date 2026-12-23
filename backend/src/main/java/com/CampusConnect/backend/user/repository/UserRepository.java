package com.CampusConnect.backend.user.repository;

import com.CampusConnect.backend.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}