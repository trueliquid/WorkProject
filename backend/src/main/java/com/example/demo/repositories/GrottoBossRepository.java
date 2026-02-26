package com.example.demo.repositories;

import com.example.demo.domain.monsters.GrottoBoss;
import org.springframework.data.repository.CrudRepository;

public interface GrottoBossRepository extends CrudRepository<GrottoBoss, Short> {

    GrottoBoss findByName(String name);
}
