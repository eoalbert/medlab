package com.edgar.repository;

import com.edgar.model.Patient;

import java.util.List;
import java.util.Optional;

public interface PatientRepository {

    void save(Patient patient);

    Optional<Patient> findById(int patientId);

    List<Patient> findAll();

    void delete(Patient patient);

    boolean existsById(int patientId);
}