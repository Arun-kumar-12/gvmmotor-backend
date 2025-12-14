package com.example.gvmmotor.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.gvmmotor.model.car;
import com.example.gvmmotor.model.carResaleBooking;
import com.example.gvmmotor.model.resaleStatus;
import com.example.gvmmotor.repository.carRepository;
import com.example.gvmmotor.repository.carResaleBookingRepository;

@Service
public class carResaleBookingService {

    @Autowired
    private carResaleBookingRepository repository;

    @Autowired
    private carRepository carRepository;

    public carResaleBooking createResaleRequest(carResaleBooking booking) {
        booking.setRequestDateMillis(System.currentTimeMillis());
        return repository.save(booking);
    }

    public List<carResaleBooking> getAllResaleBookings() {
        return repository.findAll();
    }

    public void updateStatus(Long id, resaleStatus status, Double finalAmount) {
        carResaleBooking booking = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resale booking not found"));
        booking.setStatus(status);
        booking.setFinalAmount(finalAmount);
        repository.save(booking);

        // If sale completed → mark car inactive
        if (status == resaleStatus.COMPLETED) {
            car carObj = carRepository.findById(booking.getCarId())
                    .orElseThrow(() -> new RuntimeException("Car not found"));
            carObj.setAvailableForResale(false);
            carObj.setActive(false);
            carObj.setSaleCompleted(true);
            carRepository.save(carObj);
        }else {
            car carObj = carRepository.findById(booking.getCarId())
                    .orElseThrow(() -> new RuntimeException("Car not found"));
            carObj.setActive(true);
            carObj.setSaleCompleted(false);
            carRepository.save(carObj);
        }
    }

    public List<carResaleBooking> getResaleBookingsByEmail(String email) {
        return repository.findByUserEmail(email);
    }
}
