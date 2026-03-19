package com.example.demo.controllers;

import com.example.demo.domain.dtos.CreateGrottoDto;
import com.example.demo.domain.dtos.GrottoDto;
import com.example.demo.domain.exceptions.BossNotFoundException;
import com.example.demo.domain.exceptions.NoSuchGrottoException;
import com.example.demo.services.GrottoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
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
    GrottoDto create(@Valid @RequestBody CreateGrottoDto grotto, Authentication authentication) throws BossNotFoundException {
        grottoService.saveNewGrotto(grotto, authentication.getName());
        return null;
    }

    @DeleteMapping("/grottoes/{id}")
    GrottoDto delete(@PathVariable String id, Authentication authentication) throws NoSuchGrottoException {
        return grottoService.deleteGrotto(id, authentication.getName());
    }
}
