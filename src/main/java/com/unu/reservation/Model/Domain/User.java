package com.unu.reservation.Model.Domain;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pa_users",uniqueConstraints = {
        @UniqueConstraint(name = "user_code_uc", columnNames = {"code"}),
        @UniqueConstraint(name="user_username_uc",columnNames = {"username"})
})
public class User {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "code", nullable = false,length = 60,unique = true)
    private String code;

    @Column(name = "username",nullable = false,length = 60,unique = true)
    private String username;

    @Column(name = "email",nullable = false,length = 100)
    private String email;

    @Column(name = "password",nullable = false,length = 30)
    private String password;

    @Column(name = "active", columnDefinition = "boolean default true", nullable = false)
    private boolean active;

    @Column(name = "plan")
    private String plan;


}
