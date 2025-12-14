package com.example.gvmmotor.controller;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.gvmmotor.model.bookingStatus;
import com.example.gvmmotor.model.car;
import com.example.gvmmotor.model.carBooking;
import com.example.gvmmotor.repository.carBookingRepository;
import com.example.gvmmotor.repository.carRepository;
import com.example.gvmmotor.service.carBookingService;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = {
    "http://localhost:4200",
    "https://gvmmotor-frontend.vercel.app"
}, allowCredentials = "true")
public class carBookingController {

    @Autowired
    private carBookingService service;

    @Autowired
    private carBookingRepository repository;

    @Autowired
    private carRepository carRepository;

    @PostMapping("/book")
    public ResponseEntity<?> bookCar(@RequestBody carBooking booking) {
        try {
            carBooking saved = service.bookCar(booking);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @GetMapping("/all")
    public List<carBooking> getAll() {
        return service.getAllBookings();
    }

    @GetMapping("/car/{carId}")
    public List<carBooking> getByCar(@PathVariable Long carId) {
        return service.getBookingsByCar(carId);
    }

    @PutMapping("/update-status/{bookingId}")
    public ResponseEntity<Map<String, Object>> updateBookingStatus(
            @PathVariable Long bookingId,
            @RequestParam bookingStatus status,
            @RequestParam(required = false) Double finalAmount) {

        carBooking booking = service.getBookingById(bookingId);
        booking.setStatus(status);
        if (finalAmount != null) {
            booking.setFinalAmount(finalAmount);
        }
        service.saveBooking(booking);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Booking status updated to " + status);
        response.put("bookingId", bookingId);
        response.put("status", status);
        response.put("finalAmount", finalAmount);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/orders")
public ResponseEntity<List<Map<String, Object>>> getAllBookings() {
    List<carBooking> bookings = repository.findAll();

    List<Map<String, Object>> bookingDetails = new ArrayList<>();

    for (carBooking booking : bookings) {
        Map<String, Object> details = new HashMap<>();
        details.put("id", booking.getId());
        details.put("startTime", booking.getStartTimeMillis());
        details.put("endTime", booking.getEndTimeMillis());
        details.put("status", booking.getStatus());
        details.put("userEmail", booking.getUserEmail());
        details.put("userPhone", booking.getUserPhone());

        // Fetch car details
        car carData = carRepository.findById(booking.getCarId()).orElse(null);
        details.put("car", carData);
        details.put("finalAmount",booking.getFinalAmount());
        // Fetch user info (optional)

        bookingDetails.add(details);
    }

    return ResponseEntity.ok(bookingDetails);
}

    @GetMapping("/booked-dates/{carId}")
public ResponseEntity<List<String>> getBookedDates(@PathVariable Long carId) {
    List<carBooking> bookings = service.getBookingsByCarId(carId);

    List<String> bookedDates = new ArrayList<>();

    for (carBooking booking : bookings) {
        long start = booking.getStartTimeMillis();
        long end = booking.getEndTimeMillis();

        LocalDate startDate = Instant.ofEpochMilli(start).atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate endDate = Instant.ofEpochMilli(end).atZone(ZoneId.systemDefault()).toLocalDate();

        LocalDate date = startDate;

        while (!date.isAfter(endDate)) {
            bookedDates.add(date.toString());
            date = date.plusDays(1);
        }
    }

    return ResponseEntity.ok(bookedDates);
}

    
}
