package com.ratex.dto.response;

import com.ratex.enums.UserRole;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {

    private Long Id;

    private String fullName;

    private String email;

    private UserRole role;

    private String token;

    private String tokenType;

    private Long expiresIn;

}