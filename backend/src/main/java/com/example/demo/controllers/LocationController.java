package com.example.demo.controllers;

import com.example.demo.domain.exceptions.APIErrorResponse;
import com.example.demo.domain.exceptions.LocationNotFoundException;
import com.example.demo.services.LocationService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
public class LocationController {

    private final LocationService locationService;

    @GetMapping(value = "/location/{locationHex}", produces = MediaType.IMAGE_GIF_VALUE)
    public ResponseEntity<byte[]> getArea(@PathVariable short locationHex) throws LocationNotFoundException {
        byte[] areaGif = locationService.getAreaGif(locationHex);
        return ResponseEntity.ofNullable(areaGif);
    }

    @ExceptionHandler(LocationNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public APIErrorResponse handleLocationNotFoundException(LocationNotFoundException ex) {
        return new APIErrorResponse(HttpStatus.NOT_FOUND.value(), "unknown location: " + ex.getLocation());
    }
}
