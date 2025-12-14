package com.example.gvmmotor.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.gvmmotor.model.user;
import com.example.gvmmotor.repository.userRepository;
import com.example.gvmmotor.service.userService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = {
    "http://localhost:4200",
    "https://gvmmotor-frontend.vercel.app"
},allowCredentials = "true")
public class userController {
    @Autowired
    private userService Service;
    @Autowired
    private userRepository repository;

        @PostMapping("/register")
    public ResponseEntity<String> postUser(@RequestBody @Valid user user) {
        try {
            System.out.println("Registering user with email: " + user.getEmail()); // DEBUG
            Service.addUser(user);

            return ResponseEntity.ok("User Added Successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public String login(@RequestBody user user,HttpSession session){
        String checkLogged =  Service.loginUser(user.getEmail(), user.getPassword()); 
        System.out.println(checkLogged);
         if ("User is present".equals(checkLogged)) {
            session.setAttribute("user", user.getEmail());
            System.out.println("Session set for user: " + session.getAttribute("user")); // DEBUG
        } else {
            System.out.println("Login failed for: " + user.getEmail()); // DEBUG
        }
        return checkLogged;
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "Logout successful!";
    }

    @GetMapping("/all")
    public List<user> getAllUsers() {
        return Service.getAllUsers();
    }

    @GetMapping("/{id}")
    public user getUserById(@PathVariable int id) {
        return repository.findById(id).orElse(null);
    }

    @GetMapping("/email/{email}")
    public user getUserByEmail(@PathVariable String email) {
        return repository.findByEmail(email).orElse(null);
    }

    @GetMapping("/getRole")
    public ResponseEntity<String> getRole(HttpSession session) {
    String email = (String) session.getAttribute("user");
    if (email == null) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("No user logged in");
    }

    user currentUser = Service.findByEmail(email);
    return ResponseEntity.ok(currentUser.getRole());
    }

    @PutMapping("edit/{id}")
    public user updateUser(@PathVariable int id,@RequestBody @Valid user updatedUser) {
    Optional<user> optionalUser = repository.findById(id);

    if (optionalUser.isEmpty()) {
        throw new RuntimeException("User not found with id: " + id);
    }

    user existingUser = optionalUser.get();

    // Update only allowed fields
    existingUser.setFirstName(updatedUser.getFirstName());
    existingUser.setLastName(updatedUser.getLastName());
    existingUser.setEmail(updatedUser.getEmail());
    existingUser.setPassword(updatedUser.getPassword());
    existingUser.setMobile(updatedUser.getMobile());
    return repository.save(existingUser);
}

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id) {
        try {
            Service.deleteUser(id);
            return ResponseEntity.ok("User deleted successfully!");
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("An error occurred while deleting user");
        }
    }
}
