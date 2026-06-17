package com.springsecurity.java.dto;

import com.springsecurity.java.enums.Role;
import lombok.Data;

@Data
public class UserResponseDto {
    Integer id;

    String name;

    String email;

    Role role;
}
