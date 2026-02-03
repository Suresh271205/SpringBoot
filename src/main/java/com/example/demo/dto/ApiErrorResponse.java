package com.example.demo.dto;


public class ApiErrorResponse {

    private String message;
    private int code;

    public ApiErrorResponse(String message, int code) {
        this.message = message;
        this.code = code;
    }
}
