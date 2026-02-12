package com.example.minibankAPI.service;

import com.example.minibankAPI.repository.UserRepository;
import jakarta.transaction.Transactional;

public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

}
