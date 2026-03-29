package mx.unam.aragon.ico.fe.apilibros.Excepciones;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ManejadorCentralExcepciones
{
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> manejadorExcepciones(MethodArgumentNotValidException e)
    {
        System.out.println("ERROR: No puedes dejar este campo vacío.");
        return new ResponseEntity<>("ERROR: No puedes dejar este campo vacío.", HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<String> manejadorExcepciones(HttpMessageNotReadableException e)
    {
        System.out.println("ERROR: No puedes dejar este campo vacío.");
        return new ResponseEntity<>("ERROR: No puedes dejar este campo vacío.", HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<String> manejadorExcepciones(ConstraintViolationException e)
    {
        System.out.println("ERROR: Violación de restricciones. Verifica tus datos.");
        return new ResponseEntity<>("ERROR: Violación de restricciones. Verifica tus datos.", HttpStatus.BAD_REQUEST);
    }
}
