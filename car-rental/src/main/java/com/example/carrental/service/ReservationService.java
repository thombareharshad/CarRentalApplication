package com.example.carrental.service;

import com.example.carrental.dto.CreateReservationRequest;
import com.example.carrental.entity.CarInventory;
import com.example.carrental.entity.CarType;
import com.example.carrental.entity.Reservation;
import com.example.carrental.exception.NoAvailabilityException;
import com.example.carrental.repository.CarInventoryRepository;
import com.example.carrental.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final CarInventoryRepository inventoryRepository;

    public ReservationService(ReservationRepository reservationRepository, CarInventoryRepository inventoryRepository) {
        this.reservationRepository = reservationRepository;
        this.inventoryRepository = inventoryRepository;
    }

    @Transactional
    public Reservation createReservation(CreateReservationRequest req) {
        CarType type = req.getCarType();
        LocalDateTime start = req.getStartTime().truncatedTo(ChronoUnit.MINUTES);
        LocalDateTime end = start.plusDays(req.getDays());

        CarInventory inventory = inventoryRepository.findByCarType(type)
                .orElseThrow(() -> new NoAvailabilityException("No inventory for car type: " + type));

        List<Reservation> overlapping = reservationRepository.findOverlappingReservations(type, start, end);
        if (overlapping.size() >= inventory.getQuantity()) {
            throw new NoAvailabilityException("No vehicles available for type " + type + " in requested period.");
        }

        Reservation r = new Reservation(type, start, end, req.getCustomerName());
        return reservationRepository.save(r);
    }
}
