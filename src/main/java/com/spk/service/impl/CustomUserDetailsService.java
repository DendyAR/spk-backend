package com.spk.service.impl;

import com.spk.model.Admin;
import com.spk.repository.AdminRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.userdetails.User;  // ← TAMBAHKAN INI
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final AdminRepository adminRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Admin admin = adminRepo.findByUsername(username);
        if (admin == null) throw new UsernameNotFoundException("User not found");

        return User.withUsername(admin.getUsername())
                   .password(admin.getPassword())
                   .authorities("ROLE_ADMIN")
                   .build();
    }
}
