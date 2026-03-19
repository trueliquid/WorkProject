package com.example.demo.services.impl;

import com.example.demo.domain.dtos.GrottoBossDto;
import com.example.demo.domain.mappers.GrottoBossMapper;
import com.example.demo.repositories.GrottoBossRepository;
import com.example.demo.services.GrottoBossService;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class GrottoBossServiceImpl implements GrottoBossService {

    private final GrottoBossRepository repository;
    private final GrottoBossMapper mapper;

    @Override
    public GrottoBossDto findByName(String bossName) {
        return mapper.toDto(repository.findByName(bossName));
    }
}
