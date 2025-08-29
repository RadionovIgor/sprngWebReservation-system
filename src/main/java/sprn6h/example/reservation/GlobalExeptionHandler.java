package sprn6h.example.reservation;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import sprn6h.example.reservation.controller.ReservationController;


// Обработчик ошибок
@ControllerAdvice
public class GlobalExeptionHandler {

    private static final Logger log = LoggerFactory.getLogger(ReservationController.class);


    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handlerGenericException(Exception e) {
log.info("Handle exception",e);
        return ResponseEntity.status(404).body(e.getMessage());
    }
}
