package com.example.demo.domain.dtos;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public record UserDto(
        @NotBlank(message = ERROR_MESSAGE_USERNAME_LENGTH)
        @Length(max = 255, message = ERROR_MESSAGE_USERNAME_LENGTH)
        String username,
        @NotBlank(message = ERROR_MESSAGE_PASSWORD_LENGTH)
        @Length(max = 255, message = ERROR_MESSAGE_PASSWORD_LENGTH)
        String password
) {

    private static final String ERROR_MESSAGE_USERNAME_LENGTH = "username must be between 1 and 255 characters";
    private static final String ERROR_MESSAGE_PASSWORD_LENGTH = "password must be between 1 and 255 characters";
}

