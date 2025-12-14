package com.example.gvmmotor.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.gvmmotor.model.carReview;

@Repository
public interface carReviewRepository extends JpaRepository<carReview, Long> {
    List<carReview> findByCarId(Long carId);
    Optional<carReview> findByUserEmailAndCarId(String email, Long carId);
    // Return the most recent review for a user on a car (prevents NonUniqueResultException
    // when a user may have multiple reviews). Uses Spring Data method naming to limit to one.
    Optional<carReview> findFirstByUserEmailAndCarIdOrderByIdDesc(String email, Long carId);
}
