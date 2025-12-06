package com.spk.service;

import com.spk.dto.AuthRequest;
import com.spk.dto.AuthResponse;

public interface AuthService {
    AuthResponse login(AuthRequest req);
    void register(String username, String password);
}
