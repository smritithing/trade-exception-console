package com.nomura.tradeexception.auth.service;

import com.nomura.tradeexception.auth.dto.AuthRequest;
import com.nomura.tradeexception.auth.dto.AuthResponse;
import com.nomura.tradeexception.auth.security.JwtUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final JwtUtil jwtUtil;

    public AuthService(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }


    public AuthResponse login(AuthRequest request) {

        String token = JwtUtil.generateToken(request.getUsername());
        return new AuthResponse(token);
    }
}