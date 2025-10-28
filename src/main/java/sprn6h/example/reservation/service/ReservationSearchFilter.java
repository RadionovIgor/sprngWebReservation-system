package sprn6h.example.reservation.service;


public record ReservationSearchFilter (
    Long roomId,
    Long userId,
    Integer pageSize,
    Integer pageNumber){

}
