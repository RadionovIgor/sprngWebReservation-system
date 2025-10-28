package sprn6h.example.reservation.repository;

import jakarta.validation.constraints.NotNull;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;

public record ChekAvailabilityRequest(
        @NotNull
        Long roomID,
        @NotNull
        LocalDate startDate,
        @NotNull
        LocalDate endDate
) {
}
