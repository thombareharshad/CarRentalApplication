package com.example.carrental.controller;

import com.example.carrental.dto.CreateReservationRequest;
import com.example.carrental.dto.ReservationResponse;
import com.example.carrental.entity.Reservation;
import com.example.carrental.exception.NoAvailabilityException;
import com.example.carrental.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ReservationResponse> create(@Valid @RequestBody CreateReservationRequest req) {
        Reservation r = service.createReservation(req);
        return ResponseEntity.ok(
                new ReservationResponse(r.getId(), r.getCarType(), r.getStartTime(), r.getEndTime(), r.getCustomerName())
        );
    }

    @ExceptionHandler(NoAvailabilityException.class)
    public ResponseEntity<String> handleNoAvailable(NoAvailabilityException ex) {
        return ResponseEntity.status(409).body(ex.getMessage());
    }
}
