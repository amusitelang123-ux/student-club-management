package com.club.service;

import com.club.entity.Admin;
import com.club.repository.AdminRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminService {

    private final AdminRepository adminRepository;

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public Admin login(String username, String password) {
        return adminRepository.findByUsername(username)
                .filter(a -> a.getPassword().equals(password))
                .orElse(null);
    }

    public Optional<Admin> findById(Long id) {
        return adminRepository.findById(id);
    }
}
