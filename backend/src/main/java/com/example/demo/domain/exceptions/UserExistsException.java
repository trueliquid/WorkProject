package com.example.demo.domain.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class UserExistsException extends Exception {

    private final String userName;
}
