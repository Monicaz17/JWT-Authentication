package com.monika.JWTAuthentication.entity;

import com.monika.JWTAuthentication.enums.Role;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name= "userInfo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    @Column(unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;
}
