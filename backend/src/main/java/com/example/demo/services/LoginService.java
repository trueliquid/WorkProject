package com.example.demo.services;

import com.example.demo.domain.users.UserModel;
import com.example.demo.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class LoginService implements UserDetailsService {

    UserRepository repository;

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if (username.equals("admin")) {
            return User.builder()
                    .username(username)
                    .password("admin")
                    .build();
        }

        Optional<UserModel> userOpt = repository.findByUsername(username);
        if (userOpt.isPresent()) {
            UserModel user = userOpt.get();
            return User.builder()
                    .username(user.getUsername())
                    .password(user.getPassword())
                    .build();
        } else {
            throw new UsernameNotFoundException("user not found");
        }
    }
}
