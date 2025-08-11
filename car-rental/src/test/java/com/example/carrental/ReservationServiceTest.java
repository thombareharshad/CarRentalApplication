package com.example.carrental;

import com.example.carrental.dto.CreateReservationRequest;
import com.example.carrental.entity.CarInventory;
import com.example.carrental.entity.CarType;
import com.example.carrental.entity.Reservation;
import com.example.carrental.exception.NoAvailabilityException;
import com.example.carrental.repository.CarInventoryRepository;
import com.example.carrental.repository.ReservationRepository;
import com.example.carrental.service.ReservationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ReservationServiceTest {
    private ReservationRepository reservationRepository;
    private CarInventoryRepository inventoryRepository;
    private ReservationService service;

    @BeforeEach
    void setUp() {
        reservationRepository = mock(ReservationRepository.class);
        inventoryRepository = mock(CarInventoryRepository.class);
        service = new ReservationService(reservationRepository, inventoryRepository);
    }

    @Test
    void createReservation_whenAvailable_succeeds() {
        CarInventory inv = new CarInventory(CarType.SEDAN, 2);
        when(inventoryRepository.findByCarType(CarType.SEDAN)).thenReturn(Optional.of(inv));
        when(reservationRepository.findOverlappingReservations(eq(CarType.SEDAN), any(), any()))
                .thenReturn(Collections.emptyList());
        when(reservationRepository.save(any(Reservation.class))).thenAnswer(i -> {
            Reservation r = i.getArgument(0);
            r.setId(1L);
            return r;
        });

        CreateReservationRequest req = new CreateReservationRequest();
        req.setCarType(CarType.SEDAN);
        req.setStartTime(LocalDateTime.now().plusDays(1));
        req.setDays(2);
        req.setCustomerName("A");

        Reservation saved = service.createReservation(req);
        assertNotNull(saved);
        assertEquals("A", saved.getCustomerName());
        verify(reservationRepository, times(1)).save(any());
    }

    @Test
    void createReservation_whenNoInventory_throws() {
        when(inventoryRepository.findByCarType(CarType.VAN)).thenReturn(Optional.empty());

        CreateReservationRequest req = new CreateReservationRequest();
        req.setCarType(CarType.VAN);
        req.setStartTime(LocalDateTime.now().plusDays(1));
        req.setDays(1);
        req.setCustomerName("Harsh");

        assertThrows(NoAvailabilityException.class, () -> service.createReservation(req));
        verify(reservationRepository, never()).save(any());
    }

    @Test
    void createReservation_whenFullyBooked_throws() {
        CarInventory inv = new CarInventory(CarType.SUV, 1);
        when(inventoryRepository.findByCarType(CarType.SUV)).thenReturn(Optional.of(inv));
        when(reservationRepository.findOverlappingReservations(eq(CarType.SUV), any(), any()))
                .thenReturn(Collections.singletonList(new Reservation()));

        CreateReservationRequest req = new CreateReservationRequest();
        req.setCarType(CarType.SUV);
        req.setStartTime(LocalDateTime.now().plusDays(2));
        req.setDays(1);
        req.setCustomerName("B");

        assertThrows(NoAvailabilityException.class, () -> service.createReservation(req));
        verify(reservationRepository, never()).save(any());
    }
}
