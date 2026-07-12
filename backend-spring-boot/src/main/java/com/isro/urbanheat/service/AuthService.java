package com.isro.urbanheat.service;

import com.isro.urbanheat.dto.request.LoginRequest;
import com.isro.urbanheat.dto.request.RegisterRequest;
import com.isro.urbanheat.dto.rsponse.AuthResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

}
