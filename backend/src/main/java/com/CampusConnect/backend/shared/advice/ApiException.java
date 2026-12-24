package com.CampusConnect.backend.shared.advice;

import java.util.List;
import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
@Builder
public class ApiException {
    private String message;
    private HttpStatus status;
    private List<String> subErrors;
}
