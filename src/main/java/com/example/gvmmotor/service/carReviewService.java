package com.example.gvmmotor.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.gvmmotor.model.carReview;
import com.example.gvmmotor.model.bookingStatus;
import com.example.gvmmotor.repository.carBookingRepository;
import com.example.gvmmotor.repository.carReviewRepository;

@Service
public class carReviewService {
    @Autowired
    private carReviewRepository repository;

    @Autowired
    private carBookingRepository carBookingRepository;

    public carReview addReview(carReview review) {
        boolean isEligible = carBookingRepository
            .findByCarIdAndUserEmail(review.getCarId(), review.getUserEmail())
            .stream()
            .anyMatch(b -> b.getStatus() == bookingStatus.COMPLETED);

        if (!isEligible) {
            throw new RuntimeException("You can only review after completing a booking for this car.");
        }

        return repository.save(review);
    }

    public List<carReview> getReviewsByCar(Long carId) {
        return repository.findByCarId(carId);
    }

    public void deleteReview(Long id) {
        repository.deleteById(id);
    }

    public List<carReview> getAllReviews() {
        return repository.findAll();
    }

}
