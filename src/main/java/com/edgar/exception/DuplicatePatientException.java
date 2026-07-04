package com.edgar.exception;

public class DuplicatePatientException extends RuntimeException {

    public DuplicatePatientException(int patientId) {
        super("Patient with ID " + patientId + " already exists");
    }
}