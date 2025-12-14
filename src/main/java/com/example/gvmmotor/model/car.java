package com.example.gvmmotor.model;

import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Brand is required")
    private String brand;

    @NotBlank(message = "Model is required")
    private String model;

    @NotNull(message = "Year is required")
    private Integer year;
    private String description;
    private String imageUrl;
    @Column(length = 1000)
    @JsonProperty("fullView")
    private String imageFullView;
    @Column(length = 1000)
    @JsonProperty("frontView")
    private String imageFrontView;
    @Column(length = 1000)
    @JsonProperty("backView")
    private String imageBackView;
    @Column(length = 1000)
    @JsonProperty("rightSideView")
    private String imageRightSideView;
    @Column(length = 1000)
    @JsonProperty("leftSideView")
    private String imageLeftSideView;
    @Column(length = 1000)
    @JsonProperty("interiorFrontSeat")
    private String imageInteriorFrontSeat;
    @Column(length = 1000)
    @JsonProperty("interiorBackSeat")
    private String imageInteriorBackSeat;
    @Column(length = 1000)
    @JsonProperty("interiorDashboard")
    private String imageInteriorDashboard;
    @Column(length = 1000)
    @JsonProperty("videoUrl")
    private String videoUrl;
    private String registrationNumber;
    private String color;
    private double totalKilometer;
    private int owners;
    private double mileage;
    private double costPrice;
    private Double resalePrice;
    private Double rentPerDay;
    private Double rentPerKm;
    private String carIssues;
    private boolean availableForRent;
    private boolean availableForResale;
    private LocalDate buyingDate;


    @NotBlank(message = "Type cannot be empty")
    private String type;

    @NotBlank(message = "Fuel type cannot be empty") 
    private String fuelType;

    @NotNull(message = "Seat Capacity cannot be empty")
    private int seatCapacity;

    private boolean active = true; // visible in site
    private boolean saleCompleted = false;
}
