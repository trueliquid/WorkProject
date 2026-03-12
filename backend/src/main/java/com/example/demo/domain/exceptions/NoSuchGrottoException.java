package com.example.demo.domain.exceptions;


import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class NoSuchGrottoException extends Exception {

    String id;
}
