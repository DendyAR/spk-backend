package com.spk.controller;

import com.spk.model.Admin;
import com.spk.service.AdminService;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService service;

    public AdminController(AdminService service) {
        this.service = service;
    }

    @PostMapping
    public Admin save(@RequestBody Admin admin) {
        return service.save(admin);
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Admin admin) {
        Admin data = service.findByUsername(admin.getUsername());

        Map<String, Object> response = new HashMap<>();

        if (data != null && data.getPassword().equals(admin.getPassword())) {
            response.put("success", true);
            response.put("user", data);
            response.put("token", "dummy-token-123"); // nanti diganti JWT
            return response;
        }

        response.put("success", false);
        response.put("message", "Username atau password salah");
        return response;
    }


    // ----------------------------
    // 🔥 UPDATE PROFILE ADMIN
    // ----------------------------
    @PutMapping("/{id}")
    public Admin update(
            @PathVariable Long id,
            @RequestBody Admin admin
    ) {
        return service.update(id, admin.getUsername(), admin.getPassword());
    }
}
