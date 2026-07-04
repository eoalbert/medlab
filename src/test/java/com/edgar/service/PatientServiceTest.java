package com.edgar.service;

import com.edgar.exception.DuplicatePatientException;
import com.edgar.exception.PatientNotFoundException;
import com.edgar.model.Patient;
import com.edgar.repository.InMemoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class PatientServiceTest {

    private PatientService patientService;

    @BeforeEach
    void setUp() {
        patientService = new PatientService(new InMemoryRepository<>());
    }

    @Test
    void shouldAddPatient() {
        Patient patient = new Patient(1001, "Edgar", "Albert", 43);

        patientService.addPatient(patient);

        List<Patient> patients = patientService.getAllPatients();

        assertEquals(1, patients.size());
        assertEquals(1001, patients.get(0).getPatientId());
    }

    @Test
    void shouldFindPatientById() {
        Patient patient = new Patient(1001, "Edgar", "Albert", 43);
        patientService.addPatient(patient);

        Optional<Patient> foundPatient = patientService.findPatientById(1001);

        assertTrue(foundPatient.isPresent());
        assertEquals("Edgar", foundPatient.get().getFirstName());
    }

    @Test
    void shouldReturnEmptyOptionalWhenPatientNotFound() {
        Optional<Patient> foundPatient = patientService.findPatientById(9999);

        assertTrue(foundPatient.isEmpty());
    }

    @Test
    void shouldThrowExceptionWhenPatientNotFound() {
        assertThrows(
                PatientNotFoundException.class,
                () -> patientService.getPatientByIdOrThrow(9999)
        );
    }

    @Test
    void shouldNotAllowDuplicatePatientIds() {
        Patient patient1 = new Patient(1001, "Edgar", "Albert", 43);
        Patient patient2 = new Patient(1001, "Anna", "Müller", 35);

        patientService.addPatient(patient1);

        assertThrows(
                DuplicatePatientException.class,
                () -> patientService.addPatient(patient2)
        );
    }

    @Test
    void shouldRemovePatientById() {
        Patient patient = new Patient(1001, "Edgar", "Albert", 43);
        patientService.addPatient(patient);

        patientService.removePatientById(1001);

        assertTrue(patientService.getAllPatients().isEmpty());
    }

    @Test
    void shouldReturnDefensiveCopyOfPatients() {
        Patient patient = new Patient(1001, "Edgar", "Albert", 43);
        patientService.addPatient(patient);

        List<Patient> patients = patientService.getAllPatients();
        patients.clear();

        assertEquals(1, patientService.getAllPatients().size());
    }
}