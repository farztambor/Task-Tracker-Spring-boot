package com.farz.tasks.controllers;


import com.farz.tasks.domain.dto.CustomErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({IllegalArgumentException.class})
    public ResponseEntity<CustomErrorResponse> handleExceptions(
            RuntimeException ex, WebRequest request
    ){
        CustomErrorResponse errorResponse ;
        errorResponse = new CustomErrorResponse(HttpStatus.BAD_REQUEST.value(),
                                                ex.getMessage(),
                                                request.getDescription(false));
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
}
