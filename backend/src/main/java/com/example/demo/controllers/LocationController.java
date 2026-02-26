package com.example.demo.controllers;

import com.example.demo.domain.locations.Location;
import com.example.demo.repositories.LocationRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@RestController
@AllArgsConstructor
public class LocationController {

    private final LocationRepository repository;

    private static final String URL = "https://www.woodus.com/den/games/dq9ds/tms/res/area-%s.gif";

    @GetMapping(value = "/location/{locationValue}", produces = MediaType.IMAGE_GIF_VALUE)
    public ResponseEntity<byte[]> getArea(@PathVariable short locationValue) {
        RestTemplate restTemplate = new RestTemplate();
        Optional<Location> loc = repository.findById(locationValue);
        if (loc.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Location location = loc.get();
        int area = location.getArea();
        String url = URL.formatted(area < 10 ? "0" + area : area);

        return ResponseEntity.ofNullable(restTemplate.getForObject(url, byte[].class));
    }
}
