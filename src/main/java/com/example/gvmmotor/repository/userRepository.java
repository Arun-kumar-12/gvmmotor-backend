package com.example.gvmmotor.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gvmmotor.model.user;


public interface userRepository extends JpaRepository<user,Integer>{
    Optional<user> findByEmail(String email);
}
