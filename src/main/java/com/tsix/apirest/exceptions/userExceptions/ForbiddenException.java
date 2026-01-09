package com.tsix.apirest.exceptions.userExceptions;

public class ForbiddenException extends RuntimeException {
    public ForbiddenException() {
        super("Access forbidden");
    }

    public ForbiddenException(String message) {
        super(message);
    }

    public ForbiddenException(String message, Throwable cause) {
        super(message, cause);
    }
}
