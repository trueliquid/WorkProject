package com.example.demo.repositories;

import com.example.demo.domain.entities.GrottoEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface GrottoRepository extends CrudRepository<GrottoEntity, String> {
    List<GrottoEntity> findAllByOwner(String name);
}
