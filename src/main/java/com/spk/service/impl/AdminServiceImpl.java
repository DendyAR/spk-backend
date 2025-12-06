package com.spk.service.impl;

import com.spk.model.Admin;
import com.spk.repository.AdminRepository;
import com.spk.service.AdminService;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {

    private final AdminRepository repo;

    public AdminServiceImpl(AdminRepository repo) {
        this.repo = repo;
    }

    @Override
    public Admin save(Admin admin) {
        return repo.save(admin);
    }

    @Override
    public Admin findByUsername(String username) {
        return repo.findByUsername(username);
    }

    @Override
    public Admin findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Admin update(Long id, String username, String password) {
        Admin admin = repo.findById(id).orElse(null);
        if (admin == null) return null;

        admin.setUsername(username);

        if (password != null && !password.isBlank()) {
            admin.setPassword(password); // nanti bisa di-hash
        }

        return repo.save(admin);
    }
}
