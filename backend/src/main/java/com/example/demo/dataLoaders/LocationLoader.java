package com.example.demo.dataLoaders;

import com.example.demo.domain.entities.LocationEntity;
import com.example.demo.repositories.LocationRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.stream.Stream;

@AllArgsConstructor
@Component
public class LocationLoader implements CommandLineRunner {

    private final LocationRepository repository;

    @Override
    public void run(String... args) {
        if (repository.existsById((short) 1)) {
            return;
        }

        try {
            String url = "https://docs.google.com/spreadsheets/d/1lxX6buuYrnC5mzW7Wv_2Xs5FLrGlzWQQwe-g6G8X2Rk/gviz/tq?tqx=out:csv&sheet=grottoLocations";

            InputStream is = new URI(url).toURL().openStream();
            Stream<String> lines = new BufferedReader(new InputStreamReader(is)).lines();
            List<LocationEntity> locationEntities = lines.map(line -> {
                        String[] entries = line.split(",");
                        return new LocationEntity(Short.parseShort(entries[0].substring(1, 3), 16), Byte.parseByte(entries[1].substring(1, 3)));
                    })
                    .toList();
            repository.saveAll(locationEntities);
        } catch (IOException | URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }
}
