package com.hms.exception;

public class InvalidPatientStateException extends Exception {

    private static final long serialVersionUID = 1L;

    public InvalidPatientStateException(String msg) {
        super(msg);
    }
}
