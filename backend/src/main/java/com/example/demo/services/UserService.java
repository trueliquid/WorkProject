package com.example.demo.services;

import com.example.demo.domain.exceptions.UserExistsException;

import javax.security.auth.login.CredentialException;

public interface UserService {

    String tryLogin(String username, String password) throws CredentialException;

    String register(String username, String password) throws UserExistsException;
}
