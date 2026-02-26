package com.example.demo.repositories;

import com.example.demo.domain.grottoes.Grotto;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface GrottoRepository extends CrudRepository<Grotto, String> {
    List<Grotto> findAllByOwner(String name);
}
