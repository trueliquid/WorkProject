package com.example.demo.repositories;

import com.example.demo.domain.users.UserModel;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserRepository extends CrudRepository<UserModel, Integer> {

    Optional<UserModel> findByUsername(String username);

    boolean existsByUsername(String username);

}
