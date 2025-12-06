package com.spk.service.impl;

import com.spk.dto.*;
import com.spk.model.Admin;
import com.spk.repository.AdminRepository;
import com.spk.security.JwtUtil;
import com.spk.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication; // ← INI WAJIB
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authManager;
    private final AdminRepository adminRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public AuthResponse login(AuthRequest req) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
        );

        // Dapatkan user yang login
        var user = (org.springframework.security.core.userdetails.User) auth.getPrincipal();
        String username = user.getUsername();

        // Generate token JWT
        String token = jwtUtil.generateToken(username);

        // Ambil data admin dari database
        Admin admin = adminRepo.findByUsername(username);
        if (admin == null) {
            throw new RuntimeException("User not found in database");
        }

        // Return DTO lengkap
        return new AuthResponse(
                token,
                admin.getId(),
                admin.getUsername()
        );
    }


    @Override
    public void register(String username, String password) {
        if (adminRepo.findByUsername(username) != null) {
            throw new RuntimeException("Username sudah ada");
        }
        Admin admin = new Admin();
        admin.setUsername(username);
        admin.setPassword(passwordEncoder.encode(password));
        adminRepo.save(admin);
    }
}
