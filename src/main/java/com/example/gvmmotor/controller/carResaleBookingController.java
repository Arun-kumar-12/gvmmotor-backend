package com.example.gvmmotor.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.example.gvmmotor.model.car;
import com.example.gvmmotor.model.carResaleBooking;
import com.example.gvmmotor.model.resaleStatus;
import com.example.gvmmotor.repository.carRepository;
import com.example.gvmmotor.repository.carResaleBookingRepository;
import com.example.gvmmotor.service.carResaleBookingService;

@RestController
@RequestMapping("/api/resale")
@CrossOrigin(origins = {
    "http://localhost:4200",
    "https://gvmmotor-frontend.vercel.app"
}, allowCredentials = "true")
public class carResaleBookingController {
    @Autowired
    private carResaleBookingService service;

    @Autowired
    private carResaleBookingRepository repository;

    @Autowired
    private carRepository carRepository;

    @PostMapping("/book")
    public ResponseEntity<carResaleBooking> bookResale(@RequestBody carResaleBooking booking) {
        carResaleBooking saved = service.createResaleRequest(booking);
        
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/all")
    public List<carResaleBooking> getAllBookings() {
        return service.getAllResaleBookings();
    }

    @PutMapping("/update-status/{id}")
    public ResponseEntity<Map<String, Object>> updateStatus(@PathVariable Long id, @RequestParam resaleStatus status, 
    @RequestParam(required = false) Double finalAmount) {
        service.updateStatus(id, status,finalAmount);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Booking status updated to " + status);
        response.put("status", status);
        response.put("finalAmount", finalAmount);
        return ResponseEntity.ok(response);
    }

        @GetMapping("/orders")
public ResponseEntity<List<Map<String, Object>>> getAllResaleBookings() {
    List<carResaleBooking> bookings = repository.findAll();

    List<Map<String, Object>> bookingDetails = new ArrayList<>();

    for (carResaleBooking booking : bookings) {
        Map<String, Object> details = new HashMap<>();
        details.put("id", booking.getId());
        details.put("status", booking.getStatus());
        details.put("userEmail", booking.getUserEmail());
        details.put("userPhone", booking.getUserPhone());
        details.put("expectedPrice", booking.getExpectedPrice());
        // Fetch car details
        car carData = carRepository.findById(booking.getCarId()).orElse(null);
        details.put("car", carData);
        details.put("finalAmount",booking.getFinalAmount());
        // Fetch user info (optional)

        bookingDetails.add(details);
    }

    return ResponseEntity.ok(bookingDetails);
}
}
