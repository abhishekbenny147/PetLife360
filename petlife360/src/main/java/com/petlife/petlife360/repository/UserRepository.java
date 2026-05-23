package com.petlife.petlife360.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.petlife.petlife360.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}