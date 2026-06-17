package com.springsecurity.java.service;

import com.springsecurity.java.dto.AuthResponseDto;
import com.springsecurity.java.dto.LoginRequestDto;
import com.springsecurity.java.dto.SignupRequestDto;
import com.springsecurity.java.dto.UserResponseDto;
import com.springsecurity.java.exception.InvalidCredentialsException;
import com.springsecurity.java.exception.UserExistsException;
import com.springsecurity.java.exception.UserNotFoundException;

public interface AuthService {
    AuthResponseDto login(LoginRequestDto loginRequestDto) throws UserNotFoundException, InvalidCredentialsException;
    UserResponseDto signup(SignupRequestDto signupRequestDto) throws UserExistsException;
}
