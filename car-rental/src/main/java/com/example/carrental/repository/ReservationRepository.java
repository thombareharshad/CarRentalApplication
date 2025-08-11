package com.example.carrental.repository;

import com.example.carrental.entity.CarType;
import com.example.carrental.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    @Query("SELECT r FROM Reservation r WHERE r.carType = :carType AND r.startTime < :requestedEnd AND r.endTime > :requestedStart")
    List<Reservation> findOverlappingReservations(
            @Param("carType") CarType carType,
            @Param("requestedStart") LocalDateTime requestedStart,
            @Param("requestedEnd") LocalDateTime requestedEnd
    );
}
