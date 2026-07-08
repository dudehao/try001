package com.library.service;

import com.library.entity.Admin;
import com.library.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {
    @Autowired
    private AdminRepository adminRepository;
    
    public Admin login(String adminNumber, String password) {
        Admin admin = adminRepository.findByAdminNumber(adminNumber);
        if (admin != null && admin.getPassword().equals(password)) {
            return admin;
        }
        return null;
    }
    
    public Admin getAdminByAdminNumber(String adminNumber) {
        return adminRepository.findByAdminNumber(adminNumber);
    }
}