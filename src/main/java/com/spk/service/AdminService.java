package com.spk.service;

import com.spk.model.Admin;

public interface AdminService {
    Admin save(Admin admin);
    Admin findByUsername(String username);
    Admin findById(Long id);
    Admin update(Long id, String username, String password);
}
