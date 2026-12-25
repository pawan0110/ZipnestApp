package com.tcs.zipnest.exception;

/** A business rule was broken. */
public class BusinessException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    public BusinessException(String message) { super(message); }
}
