package com.example.homework.common.handler;

import com.example.homework.common.ResponseEntity;
import com.example.homework.common.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleResourceNotFoundException(ResourceNotFoundException e) {
        return new ResponseEntity<>(
                HttpStatus.NOT_FOUND.value(),
                e.getMessage(),
                0
        );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException e) {
        // UUID 형식 오류 등 잘못된 인자 처리
        return new ResponseEntity<>(
                HttpStatus.BAD_REQUEST.value(),
                e.getMessage(),
                0
        );
    }
}

