package com.example.gvmmotor.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class carBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Long carId;

    private Long userId;

    private String userEmail;

     private String userPhone;

    @NotNull
    private Long startTimeMillis;

    @NotNull
    private Long endTimeMillis;

    private Double totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private bookingStatus status = bookingStatus.BOOKED; 

    private double finalAmount;
}
