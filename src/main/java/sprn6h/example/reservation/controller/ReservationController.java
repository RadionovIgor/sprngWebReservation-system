package sprn6h.example.reservation.controller;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import sprn6h.example.reservation.repository.Reservation;
import sprn6h.example.reservation.service.ReservationService;

import java.util.List;


@RestController
public class ReservationController {

    private static final Logger log = LoggerFactory.getLogger(ReservationController.class);

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/{id}")
    public Reservation getReservationByeId(@PathVariable("id") Long id) {
        log.info("вызван метод getReservationByeId, id ="+id); // логирование
        return reservationService.getReservationById(id);
    }

    @GetMapping()
    public List<Reservation> getAllReservations() {
        log.info("вызван метод getAllReservations"); // логирование
        return reservationService.findAllReservations();
    }


}
