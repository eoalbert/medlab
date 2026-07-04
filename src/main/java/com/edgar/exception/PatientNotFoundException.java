package com.edgar.exception;

public class PatientNotFoundException extends RuntimeException {

    public PatientNotFoundException(int patientId) {
        super("Patient with ID " + patientId + " was not found");
    }
}