package com.springsecurity.java.service;

import com.springsecurity.java.dto.UserResponseDto;
import com.springsecurity.java.entity.User;
import com.springsecurity.java.exception.UserNotFoundException;

public interface UserService {
    UserResponseDto save(User user) throws UserNotFoundException;
    User findByEmail(String email) throws UserNotFoundException;
    boolean existsByEmail(String email);
}
