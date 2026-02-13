package com.dev.tennisscoreboard.exception;

public class DataBaseConnectionException extends RuntimeException {
    public DataBaseConnectionException(String message, Throwable throwable) {
        super(message, throwable);
    }
}
