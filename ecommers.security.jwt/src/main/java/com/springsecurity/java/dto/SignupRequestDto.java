package com.springsecurity.java.dto;

import com.springsecurity.java.enums.Role;
import lombok.Data;

@Data
public class SignupRequestDto {
    String name;
   // String phone;
    String email;
    String password;
    Role role;
}
