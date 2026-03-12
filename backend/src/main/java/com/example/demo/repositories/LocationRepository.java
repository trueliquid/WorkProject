package com.example.demo.repositories;

import com.example.demo.domain.entities.LocationEntity;
import org.springframework.data.repository.CrudRepository;

public interface LocationRepository extends CrudRepository<LocationEntity, Short> {
}
