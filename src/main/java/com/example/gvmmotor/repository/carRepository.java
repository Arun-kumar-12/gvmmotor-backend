package com.example.gvmmotor.repository;

import java.util.List;
// Optional is provided by JpaRepository; no explicit import needed here

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.gvmmotor.model.car;

public interface carRepository extends JpaRepository<car, Long> {
     // JpaRepository already provides Optional<car> findById(Long id)

     List<car> findByIdNotInAndActiveTrue(List<Long> ids);

     @Query("SELECT c FROM car c WHERE c.active = true")
     List<car> findAllActiveCars();
}
