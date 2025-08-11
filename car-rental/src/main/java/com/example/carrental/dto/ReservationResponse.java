package com.example.carrental.dto;

import com.example.carrental.entity.CarType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReservationResponse {
    private Long id;
    private CarType carType;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String customerName;

    public ReservationResponse(Long id, CarType carType, LocalDateTime startTime, LocalDateTime endTime, String customerName) {
        this.id = id;
        this.carType = carType;
        this.startTime = startTime;
        this.endTime = endTime;
        this.customerName = customerName;
    }
}
