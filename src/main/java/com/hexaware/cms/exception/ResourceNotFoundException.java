package com.hexaware.cms.exception;

// Thrown when a User, Officer, Incident etc is not found by id
public class ResourceNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ResourceNotFoundException(String message) {
        super(message);
    }

}