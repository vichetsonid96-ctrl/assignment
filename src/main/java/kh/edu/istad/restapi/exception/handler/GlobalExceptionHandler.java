package kh.edu.istad.restapi.exception.handler;


import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ReflectiveOperationException.class)
    //@ResponseStatus(HttpStatus.BAD_REQUEST)

     public ResponseEntity<ProblemDetail> handle(ResponseStatusException ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                ex.getStatusCode(),
                ex.getReason()
        );
         return ResponseEntity
                 .status(ex.getStatusCode())
                 .body(problemDetail);
     }
}
