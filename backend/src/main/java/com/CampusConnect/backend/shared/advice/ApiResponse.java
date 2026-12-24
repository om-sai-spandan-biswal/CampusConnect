package com.CampusConnect.backend.shared.advice;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class ApiResponse<T> {
    private T data;
    private ApiException error;
    private LocalDateTime timestamp;

    public ApiResponse() {
        this.timestamp = LocalDateTime.now();
    }

    public ApiResponse(T data) {
        this();
        this.data = data;
    }

    public ApiResponse(ApiException error) {
        this();
        this.error = error;
    }
}
