package com.example.gvmmotor.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.gvmmotor.model.car;
import com.example.gvmmotor.model.customerOrderDto;
import com.example.gvmmotor.repository.carReviewRepository;
import com.example.gvmmotor.service.carBookingService;
import com.example.gvmmotor.service.carResaleBookingService;
import com.example.gvmmotor.service.carService;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = {
    "http://localhost:4200",
    "https://gvmmotor-frontend.vercel.app"
}, allowCredentials = "true")
public class customerOrderController {
     @Autowired
    private carBookingService rentService;

    @Autowired
    private carResaleBookingService resaleService;

    @Autowired
    private carService carService;

    @Autowired
    private carReviewRepository reviewRepo;

    @GetMapping("/customer/{email}")
    public List<customerOrderDto> getCustomerOrders(@PathVariable String email) {

        List<customerOrderDto> finalList = new ArrayList<>();

        // ---------------------------
        // RENT BOOKINGS
        // ---------------------------
        rentService.getBookingsByEmail(email).forEach(b -> {

            car carInfo = carService.getCarById(b.getCarId());

            customerOrderDto dto = new customerOrderDto();
            dto.setOrderId(b.getId());
            dto.setCarId(carInfo.getId());
            dto.setCars(carInfo);
            dto.setOrderType("RENT");
            dto.setStatus(b.getStatus().toString());
            
            dto.setStartDateMillis(b.getStartTimeMillis());
            dto.setEndDateMillis(b.getEndTimeMillis());

            dto.setFinalAmount(b.getFinalAmount());
            addReviewData(dto, email, carInfo.getId());
            finalList.add(dto);
        });

        // ---------------------------
        // RESALE BOOKINGS
        // ---------------------------
        resaleService.getResaleBookingsByEmail(email).forEach(r -> {

            car carInfo = carService.getCarById(r.getCarId());

            customerOrderDto dto = new customerOrderDto();
            dto.setOrderId(r.getId());
            dto.setCarId(carInfo.getId());
            dto.setCars(carInfo);
            dto.setOrderType("SALE");
            dto.setStatus(r.getStatus().toString());

            dto.setFinalAmount(r.getFinalAmount());
            addReviewData(dto, email, carInfo.getId());
            finalList.add(dto);
        });

        return finalList;
    }

    private void addReviewData(customerOrderDto dto, String email, Long carId) {
        // Prefer the most recent review if a user has posted multiple reviews for the same car.
        reviewRepo.findFirstByUserEmailAndCarIdOrderByIdDesc(email, carId).ifPresent(review -> {
            dto.setHasReview(true);
            dto.setReviewRating(review.getRating());
            dto.setReviewComment(review.getDescription());
        });
    }
}
