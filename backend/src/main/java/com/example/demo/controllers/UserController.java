package com.example.demo.controllers;

import com.example.demo.domain.dtos.UserDto;
import com.example.demo.domain.exceptions.APIErrorResponse;
import com.example.demo.domain.exceptions.UserExistsException;
import com.example.demo.services.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.security.auth.login.CredentialException;

@RestController
@CrossOrigin
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping(value = "/login", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> login(@Valid @RequestBody UserDto user) throws CredentialException {
        String token = userService.tryLogin(user.username(), user.password());
        return ResponseEntity.ok(token);
    }

    @PostMapping(value = "/register", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> register(@Valid @RequestBody UserDto user) throws UserExistsException {
        String token = userService.register(user.username(), user.password());

        return ResponseEntity.ok(token);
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
}
