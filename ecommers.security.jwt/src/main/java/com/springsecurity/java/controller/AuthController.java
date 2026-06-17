package com.springsecurity.java.controller;

import com.springsecurity.java.dto.AuthResponseDto;
import com.springsecurity.java.dto.LoginRequestDto;
import com.springsecurity.java.dto.SignupRequestDto;
import com.springsecurity.java.dto.UserResponseDto;
import com.springsecurity.java.exception.InvalidCredentialsException;
import com.springsecurity.java.exception.UserExistsException;
import com.springsecurity.java.exception.UserNotFoundException;
import com.springsecurity.java.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping("/api/auth")

@RequiredArgsConstructor

public class AuthController {
    private final AuthService authService;


    @PostMapping("/login")

    public ResponseEntity<AuthResponseDto>
    login(

            @RequestBody
            LoginRequestDto loginRequestDto

    ) throws UserNotFoundException, InvalidCredentialsException {

        return ResponseEntity.ok(authService.login(loginRequestDto));
    }

    @PostMapping("/signup")

    public ResponseEntity<UserResponseDto>
    signup(

            @RequestBody
            SignupRequestDto signupRequestDto

    ) throws UserExistsException {

        return ResponseEntity.status(HttpStatus.CREATED)

                .body(authService.signup(signupRequestDto));
    }
}
