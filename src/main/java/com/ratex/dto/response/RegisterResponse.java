package com.ratex.dto.response;

import com.ratex.enums.UserRole;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterResponse {

    private Long Id;

    private String fullName;

    private String email;

    private UserRole role;

    private boolean registered;

    private String message;

}