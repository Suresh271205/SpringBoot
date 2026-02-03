package com.example.demo.exception;

import com.example.demo.dto.ApiErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RssourceNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleResourceNotFound(RssourceNotFoundException exception){
        ApiErrorResponse response = new ApiErrorResponse(
                exception.getMessage(),
                404
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

}
