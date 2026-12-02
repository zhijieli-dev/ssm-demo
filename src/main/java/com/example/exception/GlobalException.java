package com.example.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Objects;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(UserBusinessException.class)
    public ResponseEntity<Object> userBusinessException(UserBusinessException exception) {
        System.out.println("Status: " + exception.getStatus() + ", Message: " + exception.getMessage());
        return ResponseEntity.badRequest().body(exception.getMessage());
    }

    @ExceptionHandler(OrderBusinessException.class)
    public ResponseEntity<Object> orderBusinessException(OrderBusinessException exception) {
        System.out.println("Status: " + exception.getStatus() + ", Message: " + exception.getMessage());
        return ResponseEntity.badRequest().body(exception.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> validationException(MethodArgumentNotValidException exception) {
        FieldError fieldError = exception.getBindingResult().getFieldError();
        String message = fieldError != null ? fieldError.getDefaultMessage() : "Richiesta non valida";
        System.out.println("Message: " + message);
        return ResponseEntity.badRequest().body(exception.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> generalException(Exception exception) {
        System.out.println("Status: 1000, Message: " + exception.getMessage());
        return ResponseEntity.badRequest().body(exception.getMessage());
    }

}
