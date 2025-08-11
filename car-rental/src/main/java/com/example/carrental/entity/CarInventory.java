package com.example.carrental.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor
@Entity
@Table(name = "car_inventory")
public class CarInventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "car_type", nullable = false, unique = true)
    private CarType carType;

    @Column(nullable = false)
    private int quantity;

    public CarInventory(CarType carType, int quantity) {
        this.carType = carType;
        this.quantity = quantity;
    }

}
