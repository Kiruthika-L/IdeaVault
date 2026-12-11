package com.ideavault.ideavault.exception;

/**
 * Thrown when a user tries to register with an email address that is already in use.
 */
public class DuplicateEmailException extends RuntimeException {

    public DuplicateEmailException(String message) {
        super(message);
    }
}
