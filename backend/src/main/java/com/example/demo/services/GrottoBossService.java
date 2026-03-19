package com.example.demo.services;

import com.example.demo.domain.dtos.GrottoBossDto;

public interface GrottoBossService {

    GrottoBossDto findByName(String bossName);
}
