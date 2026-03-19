package com.example.demo.domain.dtos;

public record GrottoBossDto(
        short id,
        String name,

        int lp,
        int mp,
        int ep,
        int gold,

        int attack,
        int defense,
        int speed,

        //TODO move group to enum
        String monsterGroup
) {
}
