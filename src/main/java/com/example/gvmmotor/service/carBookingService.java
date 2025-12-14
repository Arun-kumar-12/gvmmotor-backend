package com.example.gvmmotor.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.gvmmotor.model.bookingStatus;
import com.example.gvmmotor.model.car;
import com.example.gvmmotor.model.carBooking;
import com.example.gvmmotor.repository.carBookingRepository;
import com.example.gvmmotor.repository.carRepository;

@Service
public class carBookingService {

    @Autowired
    private carBookingRepository repository;

    @Autowired
    private carRepository carRepository;

    public carBooking bookCar(carBooking booking) {
        // Step 1: Check if car exists
        Optional<car> optionalCar = carRepository.findById(booking.getCarId());
        if (optionalCar.isEmpty()) {
            throw new RuntimeException("car not found");
        }
        car car = optionalCar.get();

        // Step 2: Check if car already booked in that time range
        List<carBooking> existing = repository
                .findByCarIdAndStartTimeMillisLessThanAndEndTimeMillisGreaterThan(
                        booking.getCarId(), booking.getEndTimeMillis(), booking.getStartTimeMillis());

                        // Only consider active BOOKED bookings
        boolean hasConflict = existing.stream()
                .anyMatch(b -> b.getStatus() == bookingStatus.BOOKED);

        if (hasConflict) {
            throw new RuntimeException("Car is already booked for the selected time slot");
        }
        if (!existing.isEmpty()) {
            throw new RuntimeException("car is already booked for the selected time slot");
        }

        // Step 3: Calculate total amount based on rentPerDay
        long durationMillis = booking.getEndTimeMillis() - booking.getStartTimeMillis();
        double days = Math.ceil(durationMillis / (1000.0 * 60 * 60 * 24)); // even partial day = full charge

        if (car.getRentPerDay() == null) {
            throw new RuntimeException("Rent per day not defined for this car");
        }

        double totalAmount = days * car.getRentPerDay();
        booking.setTotalAmount(totalAmount);

        return repository.save(booking);
    }

    public List<carBooking> getAllBookings() {
        return repository.findAll();
    }

    public List<carBooking> getBookingsByCar(Long carId) {
        return repository.findByCarId(carId);
    }

    public carBooking getBookingById(Long id) {
    return repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Booking not found"));
}

public carBooking saveBooking(carBooking booking) {
    return repository.save(booking);
}

public List<carBooking> getBookingsByEmail(String email) {
    return repository.findByUserEmail(email);
}

public List<carBooking> getBookingsByCarId(Long carId) {
    return repository.findByCarId(carId);
}
}
