package com.example.carrental.dto;

import com.example.carrental.entity.CarType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateReservationRequest {
    @NotNull
    private CarType carType;

    @NotNull
    private LocalDateTime startTime;

    @Min(1)
    private int days;

    @NotNull
    private String customerName;
}
