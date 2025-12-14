package com.example.gvmmotor.model;


import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class customerOrderDto {
    private Long orderId;
    private Long carId;
    private String carName;
    private String carBrand;
    private String orderType;  // RENT or SALE
    private String status;
    private car cars;
    private Long startDateMillis; // for rent only
    private Long endDateMillis;   // for rent only
    
    private Long saleDateMillis;  // for sale only

    private Double finalAmount;
    private boolean hasReview;
    private Integer reviewRating;
    private String reviewComment;
}
