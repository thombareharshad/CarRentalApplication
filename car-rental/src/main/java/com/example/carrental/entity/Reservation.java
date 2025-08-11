package com.example.carrental.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data @NoArgsConstructor
@Entity
@Table(name = "reservations")
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "car_type", nullable = false)
    private CarType carType;

    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;

    @Column(name = "customer_name", nullable = false)
    private String customerName;

    public Reservation(CarType carType, LocalDateTime startTime, LocalDateTime endTime, String customerName) {
        this.carType = carType;
        this.startTime = startTime;
        this.endTime = endTime;
        this.customerName = customerName;
    }
}
