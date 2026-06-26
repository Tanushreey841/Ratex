package com.ratex.entity;

import com.ratex.enums.UserRole;
import jakarta.persistence.*;
import lombok.*;
import com.ratex.entity.base.BaseEntity;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User extends BaseEntity {



    @Column(nullable = false,length = 100)
    private String fullName;

    @Column(nullable = false,unique = true,length = 100)
    private String email;

    @Column(nullable = false)
    private String getPasswordHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;

    @Column(nullable = false)
    private boolean active=true;


}