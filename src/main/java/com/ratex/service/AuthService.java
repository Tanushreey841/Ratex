package com.ratex.service;

import com.ratex.dto.request.LoginRequest;
import com.ratex.dto.request.RegisterRequest;
import com.ratex.dto.response.LoginResponse;
import com.ratex.dto.response.RegisterResponse;

public interface AuthService {

    RegisterResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

}