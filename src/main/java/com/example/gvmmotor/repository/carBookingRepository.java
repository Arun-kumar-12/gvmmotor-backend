package com.example.gvmmotor.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.gvmmotor.model.carBooking;

public interface carBookingRepository extends JpaRepository<carBooking, Long> {
    // Find bookings for a specific car
    List<carBooking> findByCarId(Long carId);
    // Find bookings for a specific user by email
    List<carBooking> findByUserEmail(String userEmail);

    // Find active bookings overlapping with given range
    List<carBooking> findByCarIdAndStartTimeMillisLessThanAndEndTimeMillisGreaterThan(
        Long carId, Long endTime, Long startTime);
    List<carBooking> findByCarIdAndUserEmail(Long carId, String userEmail);

    @Query("SELECT DISTINCT b.carId FROM carBooking b " +
       "WHERE b.status IN ('BOOKED', 'ONGOING') " +
       "AND ( (b.startTimeMillis <= :endMillis AND b.endTimeMillis >= :startMillis) )")
List<Long> findBookedCarIdsInRange(@Param("startMillis") long startMillis,
                                   @Param("endMillis") long endMillis);

}
