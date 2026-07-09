package com.springsecurity.java.service.impl;

import com.springsecurity.java.dto.AuthResponseDto;
import com.springsecurity.java.dto.LoginRequestDto;
import com.springsecurity.java.dto.SignupRequestDto;
import com.springsecurity.java.dto.UserResponseDto;
import com.springsecurity.java.entity.User;
import com.springsecurity.java.enums.Role;
import com.springsecurity.java.exception.InvalidCredentialsException;
import com.springsecurity.java.exception.UserExistsException;
import com.springsecurity.java.exception.UserNotFoundException;
import com.springsecurity.java.security.JwtUtil;
import com.springsecurity.java.service.AuthService;
import com.springsecurity.java.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service

@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

        private final UserService userService;

        private final ModelMapper modelMapper;

        private final PasswordEncoder passwordEncoder;

        private final JwtUtil jwtUtil;

    /*
        LOGIN
     */

        @Override
        public AuthResponseDto login(

                LoginRequestDto loginRequestDto

    ) throws UserNotFoundException,
                InvalidCredentialsException {

        /*
            Find User
         */

            User user =
                    userService.findByEmail(
                            loginRequestDto.getEmail()
                    );

        /*
            Validate Password
         */

            boolean isValidPassword =
                    passwordEncoder.matches(

                            loginRequestDto.getPassword(),

                            user.getPassword()
                    );

            if(!isValidPassword) {

                throw new InvalidCredentialsException(
                        "Invalid email or password"
                );
            }

        /*
            Generate Access Token
         */

            String accessToken =
                    jwtUtil.generateAccessToken(
                            user
                    );

        /*
            Generate Refresh Token
         */

            String refreshToken =
                    jwtUtil.generateRefreshToken(
                            user
                    );

        /*
            Return Response
         */

            return AuthResponseDto.builder()

                    .accessToken(accessToken)

                    .refreshToken(refreshToken)

                    .user(

                            modelMapper.map(
                                    user,
                                    UserResponseDto.class
                            )
                    )

                    .build();
        }

    /*
        SIGNUP
     */

        @Override
        public UserResponseDto signup(

                SignupRequestDto signupRequestDto

    ) throws UserExistsException {

        /*
            Check Existing User
         */



           /* userService.findByEmail(
                    signupRequestDto.getEmail()
            );*/

            if(userService.existsByEmail(signupRequestDto.getEmail())) {
                throw new UserExistsException(
                        "User already exists with email : "
                                + signupRequestDto.getEmail()
                );
            }


        /*
            DTO -> ENTITY
         */

            User user =
                    modelMapper.map(
                            signupRequestDto,
                            User.class
                    );

            if (user.getRole() == null) {
                user.setRole(Role.ROLE_CUSTOMER);
            }




        /*
            Save User
         */

            return userService.save(user);
        }
}
