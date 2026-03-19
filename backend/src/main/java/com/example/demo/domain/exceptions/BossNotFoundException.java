package com.example.demo.domain.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class BossNotFoundException extends Exception {

    private final String bossName;

}
