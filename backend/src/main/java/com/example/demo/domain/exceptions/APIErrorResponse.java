package com.example.demo.domain.exceptions;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class APIErrorResponse {

    private int statusCode;
    private String message;

    public APIErrorResponse(String message) {
        super();
        this.message = message;
    }

}
