package sprn6h.example.reservation.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sprn6h.example.reservation.repository.entity.ReservationEntity;

import java.util.List;

public interface ReservationRepository extends JpaRepository<ReservationEntity,Long> {


    @Modifying
    @Query("update ReservationEntity r set r.status=:status where r.id=:id")
    void setStatus(@Param("id") Long id,@Param("status") ReservationStatus reservationStatus);


    @Query("SELECT r.id from ReservationEntity r where" +
            " (:roomId IS NULL OR r.roomId=:roomId) and (:userId IS NULL OR r.userId=:userId)")
    List<ReservationEntity> searchAllByFilter(
            @Param("roomId") Long roomId,
            @Param("userId") Long userId,
            Pageable pageable

    );

}
