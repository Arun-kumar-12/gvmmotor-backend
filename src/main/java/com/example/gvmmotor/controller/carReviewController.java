package com.example.gvmmotor.controller;

import java.util.List;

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

import com.example.gvmmotor.model.carReview;
import com.example.gvmmotor.service.carReviewService;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = {
    "http://localhost:4200",
    "https://gvmmotor-frontend.vercel.app"
}, allowCredentials = "true")
public class carReviewController {
    
    @Autowired
    private carReviewService service;

    @PostMapping("/add")
    public ResponseEntity<?> addReview(@RequestBody carReview review) {
        try {
            carReview saved = service.addReview(review);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/car/{carId}")
    public List<carReview> getReviewsByCar(@PathVariable Long carId) {
        return service.getReviewsByCar(carId);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteReview(@PathVariable Long id) {
        service.deleteReview(id);
        return ResponseEntity.ok("Review deleted successfully.");
    }

    @GetMapping("/all")
    public List<carReview> getAllReviews() {
        return service.getAllReviews();
    }
}
