package azarquiel.cinemania.errors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalHandler {
    @ExceptionHandler
    public ResponseEntity <PeliculaExceptionRespuesta> handleException(PeliculaExcepcion e) {
        PeliculaExceptionRespuesta exception = new PeliculaExceptionRespuesta();
        exception.setMessage(e.getMessage());
        exception.setStatus(404);
        exception.setTimeStamp(System.currentTimeMillis());
        return new ResponseEntity<>(exception,org.springframework.http.HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler
    public ResponseEntity <ProtagonistaExceptionRespuesta> handleException(ProtagonistaExcepcion e) {
        ProtagonistaExceptionRespuesta exception = new ProtagonistaExceptionRespuesta();
        exception.setMessage(e.getMessage());
        exception.setStatus(500);
        exception.setTimeStamp(System.currentTimeMillis());
        return new ResponseEntity<>(exception,org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @ExceptionHandler
    public ResponseEntity <RepartoExcepcionRespuesta> handleException(RepartoExcepcion e) {
        RepartoExcepcionRespuesta exception = new RepartoExcepcionRespuesta();
        exception.setMessage(e.getMessage());
        exception.setStatus(500);
        exception.setTimeStamp(System.currentTimeMillis());
        return new ResponseEntity<>(exception,org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
