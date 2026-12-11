package com.ideavault.ideavault.exception;

/**
 * Thrown when a login attempt fails. The message is deliberately generic so callers
 * cannot tell whether the email or the password was wrong.
 */
public class InvalidCredentialsException extends RuntimeException {

    public InvalidCredentialsException(String message) {
        super(message);
    }
}
