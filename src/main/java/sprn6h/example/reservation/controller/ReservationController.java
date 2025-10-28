package sprn6h.example.reservation.controller;


import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sprn6h.example.reservation.repository.Reservation;
import sprn6h.example.reservation.service.ReservationSearchFilter;
import sprn6h.example.reservation.service.ReservationService;
import java.util.List;
import java.util.NoSuchElementException;


@RestController
@RequestMapping("/reservation")
public class ReservationController {

    private static final Logger log = LoggerFactory.getLogger(ReservationController.class);

    private final ReservationService reservationService;

    @Autowired
    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getReservationByeId(@PathVariable("id") Long id) {
        try {
            log.info("вызван метод getReservationByeId, id =" + id); // логирование
            return ResponseEntity.status(HttpStatus.OK).body(reservationService.getReservationById(id));
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(404).build();
            // return reservationService.getReservationById(id);
        }
    }

    @GetMapping()
    public ResponseEntity<List<Reservation>> getAllReservations(

            @RequestParam(name="roomId",required = false) Long roomId,
            @RequestParam(name="userId",required = false) Long userId,
            @RequestParam("pageSize") Integer pageSize,
            @RequestParam("pageNumber") Integer pageNumber
    ) {
        ReservationSearchFilter filter=new ReservationSearchFilter(
            roomId, userId, pageSize, pageNumber);

        log.info("вызван метод getAllReservations"); // логирование
        return ResponseEntity.ok(reservationService.searchAllByFilter(filter));
        // return reservationService.findAllReservations();
    }

    @PostMapping()
    public ResponseEntity<Reservation> createReservation(@RequestBody @Valid Reservation reservationToCreate) {
        log.info("вызван метод createReservation");
        return ResponseEntity.status(HttpStatus.CREATED)
                .header("test-header", "123")
                .body(reservationService.createReservation(reservationToCreate));
        //  return reservationService.createReservation(reservationToCreate);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reservation> updateReservation(@PathVariable("id") Long id,
                                                         @RequestBody @Valid Reservation reservationToUpdate) {
        log.info("вызван метод updateReservation для id={}, reservatoinToUpdate={}",
                id, reservationToUpdate);
        var updated = reservationService.updateReservation(id, reservationToUpdate);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}/cancel")
    public ResponseEntity<Void> deleteReservation(@PathVariable("id") Long id) {
        log.info("вызван метод deleteReservation для id={}", id);
        try {
            reservationService.cancelReservation(id);
            return ResponseEntity.ok().build();
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(404).build();
        }

    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<Reservation> approveReservation(@PathVariable("id") Long id) {
        log.info("вызван метод approveReservation для id={}", id);
        Reservation reservation = reservationService.approveReservation(id);
        return ResponseEntity.ok(reservation);
    }

}
