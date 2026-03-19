package com.example.demo.services.impl;

import com.example.demo.domain.entities.LocationEntity;
import com.example.demo.domain.exceptions.LocationNotFoundException;
import com.example.demo.repositories.LocationRepository;
import com.example.demo.services.LocationService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Service
@AllArgsConstructor
public class LocationServiceImpl implements LocationService {

    private final LocationRepository repository;

    private static final String URL = "https://www.woodus.com/den/games/dq9ds/tms/res/area-%s.gif";

    @Override
    public byte[] getAreaGif(short locationHex) throws LocationNotFoundException {
        RestTemplate restTemplate = new RestTemplate();
        Optional<LocationEntity> loc = repository.findById(locationHex);

        if (loc.isEmpty()) {
            throw new LocationNotFoundException(locationHex);
        }

        LocationEntity locationEntity = loc.get();
        int area = locationEntity.getArea();
        String url = URL.formatted(area < 10 ? "0" + area : area);
        return restTemplate.getForObject(url, byte[].class);
    }
}
