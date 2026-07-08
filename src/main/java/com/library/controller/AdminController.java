package com.library.controller;

import com.library.entity.Admin;
import com.library.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {
    @Autowired
    private AdminService adminService;
    
    @PostMapping("/login")
    public ResponseEntity<Admin> login(@RequestBody Map<String, String> request) {
        String adminNumber = request.get("adminNumber");
        String password = request.get("password");
        Admin admin = adminService.login(adminNumber, password);
        return admin != null ? ResponseEntity.ok(admin) : ResponseEntity.badRequest().build();
    }
}