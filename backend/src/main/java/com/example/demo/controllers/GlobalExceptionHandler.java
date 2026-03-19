package com.example.demo.controllers;

import com.example.demo.domain.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import javax.security.auth.login.CredentialException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(LocationNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public APIErrorResponse handleLocationNotFoundException(LocationNotFoundException ex) {
        return new APIErrorResponse(HttpStatus.NOT_FOUND.value(), "unknown location: " + ex.getLocation());
    }

    @ExceptionHandler(CredentialException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public APIErrorResponse handleCredentialException(CredentialException ex) {
        return new APIErrorResponse(HttpStatus.UNAUTHORIZED.value(), ex.getMessage());
    }

    @ExceptionHandler(UserExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public APIErrorResponse handleUserExistsException(UserExistsException ex) {
        return new APIErrorResponse(HttpStatus.CONTINUE.value(), "username \"" + ex.getUserName() + "\" not available taken");
    }

    @ExceptionHandler(NoSuchGrottoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public APIErrorResponse handleNoSuchGrottoException(NoSuchGrottoException ex) {
        return new APIErrorResponse(HttpStatus.NOT_FOUND.value(), "no grotto with ID: " + ex.getId());
    }

    @ExceptionHandler(BossNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public APIErrorResponse handleBossNotFoundException(BossNotFoundException ex) {
        return new APIErrorResponse(HttpStatus.NOT_FOUND.value(), "no boss with name: " + ex.getBossName());
    }
}
