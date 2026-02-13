package com.dev.tennisscoreboard.exception;

public class DaoException extends RuntimeException {
    public DaoException(String message, Throwable throwable) {
        super(message, throwable);
    }
}
