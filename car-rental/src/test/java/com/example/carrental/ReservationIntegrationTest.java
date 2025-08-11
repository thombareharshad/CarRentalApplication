package com.example.carrental;

import com.example.carrental.dto.CreateReservationRequest;
import com.example.carrental.entity.CarType;
import com.example.carrental.repository.ReservationRepository;
import com.example.carrental.service.ReservationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
class ReservationIntegrationTest {

    @Autowired
    private ReservationService reservationService;

    @Autowired
    private ReservationRepository reservationRepository;

    @Test
    void createAndPersistReservation() {
        CreateReservationRequest req = new CreateReservationRequest();
        req.setCarType(CarType.SEDAN);
        req.setStartTime(LocalDateTime.now().plusDays(5).withHour(10).withMinute(0).withSecond(0).withNano(0));
        req.setDays(3);
        req.setCustomerName("Tester");

        var saved = reservationService.createReservation(req);
        assertThat(saved.getId()).isNotNull();

        var found = reservationRepository.findById(saved.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getCustomerName()).isEqualTo("Tester");
    }
}
