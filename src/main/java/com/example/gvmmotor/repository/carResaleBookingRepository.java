package com.example.gvmmotor.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.gvmmotor.model.carResaleBooking;

@Repository
public interface carResaleBookingRepository extends JpaRepository<carResaleBooking, Long> {
    List<carResaleBooking> findByCarId(Long carId);
    List<carResaleBooking> findByUserEmail(String email);
}
