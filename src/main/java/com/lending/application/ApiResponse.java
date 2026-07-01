package com.lending.application;

import lombok.Data;

@Data
public class ApiResponse<T> {
    private boolean status;
    private String message;
    private T data;
}
