package sprn6h.example.reservation.service;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import sprn6h.example.reservation.repository.Reservation;
import sprn6h.example.reservation.repository.ReservationEntity;
import sprn6h.example.reservation.repository.ReservationRepository;
import sprn6h.example.reservation.repository.ReservationStatus;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ReservationService {

    private static final Logger log = LoggerFactory.getLogger(ReservationService.class);
    private final AtomicLong idCounter;

    private final Map<Long, Reservation> reservationMap;

    private final ReservationRepository repository;

    public ReservationService(ReservationRepository repository) {
        this.repository = repository;
        reservationMap = new HashMap<>();
        idCounter = new AtomicLong();
    }

    public Reservation getReservationById(Long id) {
        if (!reservationMap.containsKey(id)) {
            throw new NoSuchElementException("Not found reservation by id = " + id);
        }
        return reservationMap.get(id);

    }

    public List<Reservation> findAllReservations() {

        List<ReservationEntity> allEntities = repository.findAll();
        return allEntities.stream()
                .map(it ->
                        new Reservation(
                                it.getId(),
                                it.getUserId(),
                                it.getRoomId(),
                                it.getStartDate(),
                                it.getEndDate(),
                                it.getStatus()
                        ))
                .toList();
    }

    public Reservation createReservation(Reservation reservationToCreate) {
        if (reservationToCreate.id() != null) {
            throw new IllegalArgumentException("Id should be empty");
        }
        if (reservationToCreate.status() != null) {
            throw new IllegalArgumentException("Status should be empty");
        }
        Reservation newReservation = new Reservation(
                idCounter.incrementAndGet(),
                reservationToCreate.userId(),
                reservationToCreate.roomId(),
                reservationToCreate.startDate(),
                reservationToCreate.endDate(),
                ReservationStatus.PENDING);
        reservationMap.put(newReservation.id(), newReservation);
        return newReservation;

    }

    public Reservation updateReservation(Long id, Reservation reservationToUpdate) {
        if (!reservationMap.containsKey(id)) {
            throw new NoSuchElementException("Not found reservation by id = " + id);
        }
        Reservation reservation = reservationMap.get(id);
        if (reservation.status() != ReservationStatus.PENDING) {
            throw new IllegalStateException("Не может быть изменен статус=" + reservation.status());
        }
        Reservation updatedReservation = new Reservation(
                reservation.id(),
                reservationToUpdate.userId(),
                reservationToUpdate.roomId(),
                reservationToUpdate.startDate(),
                reservationToUpdate.endDate(),
                ReservationStatus.PENDING);
        reservationMap.put(reservation.id(), updatedReservation);
        return updatedReservation;
    }

    public void deleteReservation(Long id) {
        if (!reservationMap.containsKey(id)) {
            throw new NoSuchElementException("Not found reservation by id = " + id);
        }
        reservationMap.remove(id);
    }

    public Reservation approveReservation(Long id) {
        if (!reservationMap.containsKey(id)) {
            throw new NoSuchElementException("Not found reservation by id = " + id);
        }
        Reservation reservationA = reservationMap.get(id);
        if (reservationA.status() != ReservationStatus.PENDING) {
            throw new IllegalStateException("Не может быть подтвержден статус=" + reservationA.status());
        }
        boolean isConflict = isReservationConflict(reservationA);
        if (isConflict) {
            throw new IllegalStateException("Не может быть подтвержден, потому что конфликт, статус=" + reservationA.status());
        }
        Reservation approvedReservation = new Reservation(
                reservationA.id(),
                reservationA.userId(),
                reservationA.roomId(),
                reservationA.startDate(),
                reservationA.endDate(),
                ReservationStatus.APPROVED);
        reservationMap.put(reservationA.id(), approvedReservation);

        return approvedReservation;
    }

    private boolean isReservationConflict(Reservation reservation) {
        for (Reservation existingReservation : reservationMap.values()) {
            if (reservation.id().equals(existingReservation.id())) {
                continue;
            }
            if (!reservation.roomId().equals(existingReservation.roomId())) {
                continue;
            }
            if (!existingReservation.status().equals(ReservationStatus.APPROVED)) {
                continue;
            }
            if (reservation.startDate().isBefore(existingReservation.endDate())
                    && existingReservation.startDate().isBefore(reservation.endDate())) {
                return true;
            }
        }
        return false;
    }
}
