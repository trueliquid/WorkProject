package com.example.demo.domain.grottoes;

import lombok.Getter;

@Getter
public enum Rank {
    ONE("02"),
    TWO("38"),
    THREE("3D"),
    FOUR("4C"),
    FIVE("51"),
    SIX("65"),
    SEVEN("79"),
    EIGHT("8D"),
    NINE("A1"),
    TEN("B5"),
    ELVEN("C9"),
    TWELVE("DD");

    private final String id;

    Rank(String identifier) {
        this.id = identifier;
    }
}
