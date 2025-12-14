package com.example.gvmmotor.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.gvmmotor.model.user;
import com.example.gvmmotor.repository.userRepository;

@Service
public class userService {
    @Autowired
    private userRepository repository;

    public user addUser(user user){
         Optional<user> existingUser = repository.findByEmail(user.getEmail());
         System.out.println(existingUser);
        if (existingUser.isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        System.out.println("Adding user with email: " + user.getEmail()); // DEBUG
        long userCount = repository.count();

        // First user becomes ADMIN
        if (userCount == 0) {
            user.setRole("ADMIN");
        } else {
            user.setRole(user.getRole());
        }
        return repository.save(user);
    }

    public String loginUser(String email, String password) {
    Optional<user> optionalUser = repository.findByEmail(email);
    if (optionalUser.isPresent()) {
        user userData = optionalUser.get();
        if (userData.getPassword().equals(password)) {
            return "User is present";
        } else {
            return "Password does not match";
        }
    } else {
        return "User not found, please register";
    }
}

    public List<user> getAllUsers() {
        return repository.findAll();
    }

    public user findByEmail(String email) {
        Optional<user> optionalUser = repository.findByEmail(email);
        return optionalUser.orElse(null); // or throw exception if preferred
    }

    public void deleteUser(int id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("User not found with ID: " + id);
        }
        repository.deleteById(id);
    }
}
