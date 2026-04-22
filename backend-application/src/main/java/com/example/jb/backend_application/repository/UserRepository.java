package com.example.jb.backend_application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.jb.backend_application.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}