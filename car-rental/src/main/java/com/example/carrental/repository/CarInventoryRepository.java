package com.example.carrental.repository;

import com.example.carrental.entity.CarInventory;
import com.example.carrental.entity.CarType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CarInventoryRepository extends JpaRepository<CarInventory, Long> {
    Optional<CarInventory> findByCarType(CarType carType);
}
