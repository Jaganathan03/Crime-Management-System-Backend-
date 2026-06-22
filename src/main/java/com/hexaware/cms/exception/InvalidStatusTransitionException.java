package com.hexaware.cms.exception;

// Thrown when trying an invalid status change
// e.g. closing an incident that is still INITIATED (not yet ACTIVE)
public class InvalidStatusTransitionException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public InvalidStatusTransitionException(String message) {
        super(message);
    }

}