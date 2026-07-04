package com.edgar.service;

import com.edgar.exception.DuplicatePatientException;
import com.edgar.exception.PatientNotFoundException;
import com.edgar.model.Patient;
import com.edgar.repository.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PatientService {

    private final Repository<Patient> patientRepository;

    public PatientService(Repository<Patient> patientRepository) {
        if (patientRepository == null) {
            throw new IllegalArgumentException("Patient repository must not be null");
        }

        this.patientRepository = patientRepository;
    }

    public void addPatient(Patient patient) {

        if (patient == null) {
            throw new IllegalArgumentException("Patient must not be null");
        }

        if (patientRepository.existsById(patient.getPatientId())) {
            throw new DuplicatePatientException(patient.getPatientId());
        }

        patientRepository.save(patient);
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Optional<Patient> findPatientById(int patientId) {
        return patientRepository.findById(patientId);
    }

    public Patient getPatientByIdOrThrow(int patientId) {
        return patientRepository.findById(patientId)
                .orElseThrow(() -> new PatientNotFoundException(patientId));
    }

    public void removePatientById(int patientId) {
        Patient patient = getPatientByIdOrThrow(patientId);
        patientRepository.delete(patient);
    }

    public List<Patient> findPatientsOlderThan(int age) {
        return patientRepository.findAll()
                .stream()
                .filter(patient -> patient.getAge() > age)
                .collect(Collectors.toList());
    }

    public List<Patient> findPatientsByLastName(String lastName) {
        return patientRepository.findAll()
                .stream()
                .filter(patient -> patient.getLastName().equalsIgnoreCase(lastName))
                .collect(Collectors.toList());
    }

    public List<Patient> getPatientsSortedByAge() {
        return patientRepository.findAll()
                .stream()
                .sorted(Comparator.comparingInt(Patient::getAge))
                .collect(Collectors.toList());
    }

    public List<Patient> getPatientsSortedByLastName() {
        return patientRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(Patient::getLastName))
                .collect(Collectors.toList());
    }

    public long countPatientsOlderThan(int age) {
        return patientRepository.findAll()
                .stream()
                .filter(patient -> patient.getAge() > age)
                .count();
    }

    public Optional<Patient> findOldestPatient() {
        return patientRepository.findAll()
                .stream()
                .max(Comparator.comparingInt(Patient::getAge));
    }

    public void printAllPatients() {
        patientRepository.findAll()
                .forEach(System.out::println);
    }
}