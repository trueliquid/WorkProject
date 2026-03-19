package com.example.demo.repositories;

import com.example.demo.domain.entities.GrottoBossEntity;
import org.springframework.data.repository.CrudRepository;

public interface GrottoBossRepository extends CrudRepository<GrottoBossEntity, Short> {

    GrottoBossEntity findByName(String name);
}
