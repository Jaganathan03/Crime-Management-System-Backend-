package com.hexaware.cms.exception;

// Thrown when registering with an email/aadhaar/PAN/badge number that already exists
public class DuplicateResourceException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public DuplicateResourceException(String message) {
        super(message);
    }

}