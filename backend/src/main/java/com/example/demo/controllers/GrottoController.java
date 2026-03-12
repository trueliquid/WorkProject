package com.example.demo.controllers;

import com.example.demo.domain.dtos.CreateGrottoDto;
import com.example.demo.domain.dtos.GrottoDto;
import com.example.demo.domain.exceptions.APIErrorResponse;
import com.example.demo.domain.exceptions.NoSuchGrottoException;
import com.example.demo.services.GrottoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
public class GrottoController {

    private final GrottoService grottoService;

    @GetMapping("/grottoes")
    List<GrottoDto> all(Authentication authentication) {
        return grottoService.getAllGrottoesOfOwner(authentication.getName());
    }

    @GetMapping("/grottoes/{id}")
    GrottoDto findById(@PathVariable String id, Authentication authentication) throws NoSuchGrottoException {
        return grottoService.getGrotto(id, authentication.getName());
    }

    @PostMapping("/grottoes")
    GrottoDto create(@Valid @RequestBody CreateGrottoDto grotto, Authentication authentication) {
        return grottoService.saveNewGrotto(grotto, authentication.getName());
    }

    @DeleteMapping("/grottoes/{id}")
    GrottoDto delete(@PathVariable String id, Authentication authentication) throws NoSuchGrottoException {
        return grottoService.deleteGrotto(id, authentication.getName());
    }

    @ExceptionHandler(NoSuchGrottoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public APIErrorResponse handleNoSuchGrottoException(NoSuchGrottoException ex) {
        return new APIErrorResponse(HttpStatus.NOT_FOUND.value(), "no grotto with ID: " + ex.getId());
    }
}
