package com.example.journalApp.exception;

import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Only database errors are handled here. Spring already returns the right 400/404 for the rest.
    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<String> handleDbError(DataAccessException ex) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body("Database is currently unavailable. Please try again later.");
    }

    // Spring's default logs the rejected value, which could be a password. Answer 400 and log nothing.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleInvalid(MethodArgumentNotValidException ex) {
        return ResponseEntity.badRequest().body("Invalid request");
    }
}
