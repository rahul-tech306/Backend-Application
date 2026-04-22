package com.example.jb.backend_application.service;


import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.example.jb.backend_application.model.User;
import com.example.jb.backend_application.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User createUser(User user) {
        return repo.save(user);
    }

    @Cacheable("users")
    public List<User> getAllUsers() {
        return repo.findAll();
    }
}