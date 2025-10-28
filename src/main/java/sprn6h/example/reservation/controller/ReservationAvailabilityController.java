package sprn6h.example.reservation.controller;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sprn6h.example.reservation.repository.CheckAvailabilityResponse;
import sprn6h.example.reservation.repository.ChekAvailabilityRequest;
import sprn6h.example.reservation.service.ReservationAvailabilityService;

@RestController
@RequestMapping("/reservation/availability")
public class ReservationAvailabilityController {

    private final ReservationAvailabilityService service;
    private static final Logger log = LoggerFactory.getLogger(ReservationController.class);

    public ReservationAvailabilityController(ReservationAvailabilityService service) {
        this.service = service;
    }

    @PostMapping("/check")
    public ResponseEntity<CheckAvailabilityResponse> checkAvailability(@Valid ChekAvailabilityRequest request) {

        log.info("Вызван метод checkAvailability: request={}", request);
        Boolean isAvailable = service.isReservationAvailable(request.roomID(), request.startDate(), request.endDate())
        return ResponseEntity.status(200).body();
    }
}
