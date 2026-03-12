package com.example.demo.domain.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class NoSuchRankException extends Exception {

    private final String rank;
}
