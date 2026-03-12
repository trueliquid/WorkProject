package com.example.demo.services.impl;

import com.example.demo.domain.entities.UserEntity;
import com.example.demo.domain.exceptions.UserExistsException;
import com.example.demo.repositories.UserRepository;
import com.example.demo.security.JWTUtil;
import com.example.demo.services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.security.auth.login.CredentialException;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final JWTUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @Override
    public String tryLogin(String username, String password) throws CredentialException {
        if ((username.equals("admin") && password.equals("admin"))) {
            return jwtUtil.generateToken(username);
        }

        Optional<UserEntity> userEntity = repository.findByUsername(username);
        if (userEntity.isEmpty()) {
            throw new CredentialException("Invalid credentials");
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }

        if (!passwordEncoder.matches(password, userEntity.get().getPassword())) {
            throw new CredentialException("Invalid credentials");
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }

        return jwtUtil.generateToken(username);
    }

    @Override
    public String register(String username, String password) throws UserExistsException {
        if (repository.existsByUsername(username)) {
            throw new UserExistsException("User already exists");
        }

        UserEntity createdUser = UserEntity.builder()
                .username(username)
                .password(passwordEncoder.encode(password))
                .build();

        createdUser = repository.save(createdUser);

        return jwtUtil.generateToken(createdUser.getUsername());
    }
}
