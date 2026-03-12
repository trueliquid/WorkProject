package com.example.demo.domain.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class LocationNotFoundException extends Exception {

    private final short location;
}
