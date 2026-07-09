package com.springsecurity.java.entity;

import com.springsecurity.java.enums.Role;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.List;
@Data
@Entity
@Table(name = "users")
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @Column(unique = true)
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        System.out.println("Email = " + email);
        System.out.println("Role = " + role);
        System.out.println("========== DEBUG ==========");
        System.out.println("User ID : " + id);
        System.out.println("Email   : " + email);
        System.out.println("Role    : " + role);
        System.out.println("===========================");

        if (role == null) {
            throw new IllegalStateException("Role is NULL for user: " + email);
        }
        return List.of(new SimpleGrantedAuthority(role.name()));
    }

    @Override
    public String getUsername() {
        return this.email;
    }


}
