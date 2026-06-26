package com.ratex.mapper;

import com.ratex.dto.request.RegisterRequest;
import com.ratex.dto.response.LoginResponse;
import com.ratex.dto.response.RegisterResponse;
import com.ratex.dto.response.UserResponse;
import com.ratex.entity.User;
import org.springframework.stereotype.Component;

@Component
public class EntityMapper {

    /**
     * RegisterRequest -> User
     */
    public User toUser(RegisterRequest request) {

        if (request == null) {
            return null;
        }

        return User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                // Raw password temporarily.
                // BCrypt encoding will be done in AuthServiceImpl.
                .passwordHash(request.getPassword())
                .role(request.getRole())
                .active(true)
                .build();
    }

    /**
     * User -> UserResponse
     */
    public UserResponse toUserResponse(User user) {

        if (user == null) {
            return null;
        }

        return UserResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .role(user.getRole())
                .active(user.isActive())
                .build();
    }

    /**
     * User -> RegisterResponse
     */
    public RegisterResponse toRegisterResponse(User user) {

        if (user == null) {
            return null;
        }

        return RegisterResponse.builder()
                .Id(user.getId())      // change to .id(...) after renaming field
                .fullName(user.getFullName())
                .email(user.getEmail())
                .role(user.getRole())
                .registered(true)
                .message("Registration completed successfully.")
                .build();
    }

    /**
     * User -> LoginResponse
     */
    public LoginResponse toLoginResponse(User user,
                                         String token,
                                         Long expiresIn) {

        if (user == null) {
            return null;
        }

        return LoginResponse.builder()
                .Id(user.getId())      // change to .id(...) after renaming field
                .fullName(user.getFullName())
                .email(user.getEmail())
                .role(user.getRole())
                .token(token)
                .tokenType("Bearer")
                .expiresIn(expiresIn)
                .build();
    }

}