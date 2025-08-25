package sprn6h.example.reservation.service;


import org.springframework.stereotype.Service;
import sprn6h.example.reservation.repository.Reservation;
import sprn6h.example.reservation.repository.ReservationStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class ReservationService {

    private final Map<Long, Reservation> reservationMap = Map.of(
            1L, new Reservation(1L,
                    13L,
                    96L,
                    LocalDate.now(),
                    LocalDate.now().plusDays(5),
                    ReservationStatus.APPROVED),
            2L, new Reservation(2L,
                    26L,
                    44L,
                    LocalDate.now(),
                    LocalDate.now().plusDays(1),
                    ReservationStatus.APPROVED),
            3L, new Reservation(3L,
                    31L,
                    112L,
                    LocalDate.now(),
                    LocalDate.now().plusDays(9),
                    ReservationStatus.APPROVED)
    );

    public Reservation getReservationById(Long id) {
        if (!reservationMap.containsKey(id)) {
            throw new NoSuchElementException("Not found reservation by id = " + id);
        }
        return reservationMap.get(id);

    }

    public List<Reservation> findAllReservations() {
        return reservationMap.values().stream().toList();
    }
}
