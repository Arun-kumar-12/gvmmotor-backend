package com.example.gvmmotor.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.gvmmotor.model.car;
import com.example.gvmmotor.repository.carBookingRepository;
import com.example.gvmmotor.repository.carRepository;

@Service
public class carService {
    @Autowired
    private carRepository repository;

    @Autowired
    private carBookingRepository bookingRepository;

    public car addCar(car car) {
        return repository.save(car);
    }

    public List<car> getAllCars() {
        return repository.findAll();
    }

    public car getCarById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("car not found with id: " + id));
    }

    public car updateCar(Long id, car updatedCar) {
        car existingCar = getCarById(id);
        System.out.println(updatedCar);
        existingCar.setBrand(updatedCar.getBrand());
        existingCar.setModel(updatedCar.getModel());
        existingCar.setYear(updatedCar.getYear());
    existingCar.setImageUrl(updatedCar.getImageUrl());
    // Persist additional image and video fields if provided in request body
    existingCar.setImageFullView(updatedCar.getImageFullView());
    existingCar.setImageFrontView(updatedCar.getImageFrontView());
    existingCar.setImageBackView(updatedCar.getImageBackView());
    existingCar.setImageRightSideView(updatedCar.getImageRightSideView());
    existingCar.setImageLeftSideView(updatedCar.getImageLeftSideView());
    existingCar.setImageInteriorFrontSeat(updatedCar.getImageInteriorFrontSeat());
    existingCar.setImageInteriorBackSeat(updatedCar.getImageInteriorBackSeat());
    existingCar.setImageInteriorDashboard(updatedCar.getImageInteriorDashboard());
    existingCar.setVideoUrl(updatedCar.getVideoUrl());
        existingCar.setRegistrationNumber(updatedCar.getRegistrationNumber());
        existingCar.setColor(updatedCar.getColor());
        existingCar.setTotalKilometer(updatedCar.getTotalKilometer());
        existingCar.setCostPrice(updatedCar.getCostPrice());
        existingCar.setOwners(updatedCar.getOwners());
        existingCar.setMileage(updatedCar.getMileage());
        existingCar.setResalePrice(updatedCar.getResalePrice());
        existingCar.setRentPerDay(updatedCar.getRentPerDay());
        existingCar.setRentPerKm(updatedCar.getRentPerKm());
        existingCar.setAvailableForRent(updatedCar.isAvailableForRent());
        existingCar.setAvailableForResale(updatedCar.isAvailableForResale());
        existingCar.setBuyingDate(updatedCar.getBuyingDate());
        existingCar.setFuelType(updatedCar.getFuelType());
        existingCar.setSeatCapacity(updatedCar.getSeatCapacity());
        existingCar.setType(updatedCar.getType());
        existingCar.setDescription(updatedCar.getDescription());
        existingCar.setCarIssues(updatedCar.getCarIssues());
        return repository.save(existingCar);
    }

    public void deleteCar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("car not found with id: " + id);
        }
        repository.deleteById(id);
    }

    public List<car> findAvailableCars(long startMillis, long endMillis) {
        // 1️⃣ Get all booked carIds in that range
        List<Long> bookedCarIds = bookingRepository.findBookedCarIdsInRange(startMillis, endMillis);

        // 2️⃣ Return cars not in booked list
        if (bookedCarIds.isEmpty()) {
            return repository.findAllActiveCars(); // custom method: where isActive = true
        } else {
            return repository.findByIdNotInAndActiveTrue(bookedCarIds);
        }
    }
}
