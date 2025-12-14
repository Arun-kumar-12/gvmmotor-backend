package com.example.gvmmotor.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Data
@Table(name = "car_resale_booking")
public class carResaleBooking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long carId;

    private String userEmail;
    private String userPhone;

    private Double expectedPrice;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private resaleStatus status = resaleStatus.PENDING; // default

    private double finalAmount;
    private Long requestDateMillis;
}
