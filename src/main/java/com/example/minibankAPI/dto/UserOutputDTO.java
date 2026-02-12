package com.example.minibankAPI.dto;

import com.example.minibankAPI.domain.User;

public record UserOutputDTO(
        Long id,
        String name,
        String email
) {
    public UserOutputDTO (User user){
        this(user.getId(), user.getName(), user.getEmail());
    }
}