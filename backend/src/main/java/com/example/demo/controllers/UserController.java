package com.example.demo.controllers;

import com.example.demo.domain.dtos.UserDto;
import com.example.demo.domain.exceptions.UserExistsException;
import com.example.demo.services.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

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
}
