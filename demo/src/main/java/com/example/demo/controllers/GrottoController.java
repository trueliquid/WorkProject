package com.example.demo.controllers;

import com.example.demo.domain.grottoes.Grotto;
import com.example.demo.domain.grottoes.Rank;
import com.example.demo.repositories.GrottoRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
public class GrottoController {

    private final GrottoRepository grottoRepository;

    @GetMapping("/grottoes")
    List<Grotto> all(Authentication authentication) {
        return grottoRepository.findAllByOwner(authentication.getName());
    }

    @PostMapping("/grottoes")
    Grotto create(@RequestBody Grotto grotto, Authentication authentication) {
        String username = authentication.getName();
        grotto.setOwner(username);
        return grottoRepository.save(grotto);
    }

    @GetMapping("/grottoes/{id}")
    ResponseEntity<Grotto> findById(@PathVariable String id, Authentication authentication) {
        var grotto = grottoRepository.findById(id);

        if (grotto.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        if (!grotto.get().getOwner().equals(authentication.getName())) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.of(grotto);
    }

    @DeleteMapping("/grottoes/{id}")
    ResponseEntity<Grotto> delete(@PathVariable String id, Authentication authentication) {
        Optional<Grotto> grotto = grottoRepository.findById(id);


        if (grotto.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        if (!grotto.get().getOwner().equals(authentication.getName())) {
            return ResponseEntity.noContent().build();
        }

        grottoRepository.deleteById(id);
        return ResponseEntity.of(grotto);
    }

    @GetMapping("/grottoes/rank/{rank}")
    String getRank(@PathVariable String rank) {
        return Rank.valueOf(rank).getId();
    }
}
