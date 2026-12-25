package com.tcs.zipnest.exception;

/** Wraps SQLException so callers get one unchecked exception type. */
public class DaoException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    public DaoException(String message, Throwable cause) { super(message, cause); }
}
