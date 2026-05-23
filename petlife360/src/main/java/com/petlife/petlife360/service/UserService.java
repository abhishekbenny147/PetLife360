package com.petlife.petlife360.service;

import org.springframework.stereotype.Service;

import com.petlife.petlife360.entity.User;
import com.petlife.petlife360.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepo;

    // constructor injection
    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    // ================= REGISTER =================
    public boolean register(User user) {

        // check if email already exists
        User existing = userRepo.findByEmail(user.getEmail());
        if (existing != null) {
            return false; // email already used
        }

        // save user directly (plain password for now)
        userRepo.save(user);
        return true;
    }

    // ================= LOGIN =================
    public User login(String email, String password) {

        User user = userRepo.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {
            return user; // login success
        }

        return null; // login failed
    }
}