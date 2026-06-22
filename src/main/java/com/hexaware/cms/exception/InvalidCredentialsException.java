package com.hexaware.cms.exception;

// Thrown during login when email/password is invalid
public class InvalidCredentialsException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public InvalidCredentialsException(String message) {
        super(message);
    }

}