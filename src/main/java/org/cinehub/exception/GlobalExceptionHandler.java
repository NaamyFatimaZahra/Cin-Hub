package org.cinehub.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    private ResponseEntity<Object> buildResponse(HttpStatus status, String error, String message) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", status.value());
        body.put("error", error);
        body.put("message", message);
        return new ResponseEntity<>(body, status);
    }

    @ExceptionHandler(FilmNotFoundException.class)
    public ResponseEntity<Object> handleNotFound(FilmNotFoundException ex) {
        return buildResponse(HttpStatus.NOT_FOUND, "Film introuvable", ex.getMessage());
    }

    @ExceptionHandler(FilmValidationException.class)
    public ResponseEntity<Object> handleValidation(FilmValidationException ex) {
        return buildResponse(HttpStatus.BAD_REQUEST, "Erreur de validation", ex.getMessage());
    }

    @ExceptionHandler(FilmBusinessException.class)
    public ResponseEntity<Object> handleBusiness(FilmBusinessException ex) {
        return buildResponse(HttpStatus.CONFLICT, "Erreur métier", ex.getMessage());
    }

    @ExceptionHandler(FilmRepositoryException.class)
    public ResponseEntity<Object> handleRepository(FilmRepositoryException ex) {
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Erreur base de données", ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGeneric(Exception ex) {
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Erreur interne du serveur", ex.getMessage());
    }
}
