package com.alessandromelo.security.exception;

public class InvalidRoleException extends RuntimeException {
    public InvalidRoleException() {
        super("It is not possible to register a new user with the OWNER role!");
    }
}
