package com.example.minibankAPI.repository;

import com.example.minibankAPI.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long>{
    Optional<User> findByDocument(String document);
}
