package com.edgar.repository;

import com.edgar.model.Patient;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryPatientRepository implements PatientRepository {

    private final List<Patient> patients;

    public InMemoryPatientRepository() {
        this.patients = new ArrayList<>();
    }

    @Override
    public void save(Patient patient) {
        patients.add(patient);
    }

    @Override
    public Optional<Patient> findById(int patientId) {
        return patients.stream()
                .filter(patient -> patient.getPatientId() == patientId)
                .findFirst();
    }

    @Override
    public List<Patient> findAll() {
        return new ArrayList<>(patients);
    }

    @Override
    public void delete(Patient patient) {
        patients.remove(patient);
    }

    @Override
    public boolean existsById(int patientId) {
        return findById(patientId).isPresent();
    }
}