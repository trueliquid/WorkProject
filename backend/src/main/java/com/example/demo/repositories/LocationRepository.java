package com.example.demo.repositories;

import com.example.demo.domain.locations.Location;
import org.springframework.data.repository.CrudRepository;

public interface LocationRepository extends CrudRepository<Location, Short> {
}
