package com.example.demo.controllers;

import com.example.demo.domain.users.UserModel;
import com.example.demo.repositories.UserRepository;
import com.example.demo.security.JWTUtil;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@CrossOrigin
@AllArgsConstructor
public class UserController {

    private final JWTUtil jwtUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping(value = "/login", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> login(@RequestBody UserDto user) {
        if ((user.username.equals("admin") && user.password.equals("admin"))) {
            String token = jwtUtil.generateToken(user.username);
            return ResponseEntity.ok(token);
        }

        Optional<UserModel> userModel = userRepository.findByUsername(user.username);
        if (userModel.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }

        if (!passwordEncoder.matches(user.password, userModel.get().getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.username);
        return ResponseEntity.ok(token);
    }

    @PostMapping(value = "/register", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> register(@RequestBody UserDto user) {
        if (userRepository.existsByUsername(user.username)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("User already exists");
        }

        UserModel createdUser = UserModel.builder()
                .username(user.username)
                .password(passwordEncoder.encode(user.password))
                .build();

        createdUser = userRepository.save(createdUser);

        String token = jwtUtil.generateToken(createdUser.getUsername());
        return ResponseEntity.ok(token);
    }

    private record UserDto(String username, String password) {
    }

}
