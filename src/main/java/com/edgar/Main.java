package com.edgar;

import com.edgar.interpretation.CrpInterpretationStrategy;
import com.edgar.interpretation.HemoglobinInterpretationStrategy;
import com.edgar.labtest.LabTest;
import com.edgar.labtest.TestFactory;
import com.edgar.labtest.TestType;
import com.edgar.model.Patient;
import com.edgar.model.ResultStatus;
import com.edgar.model.Sample;
import com.edgar.model.SampleType;
import com.edgar.model.TestResult;
import com.edgar.repository.JdbcPatientRepository;
import com.edgar.repository.Repository;
import com.edgar.service.PatientService;
import com.edgar.service.ResultService;

import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        /*
         * LESSON 17:
         * JDBC Repository
         *
         * This stores patients in an H2 database file:
         * data/medat-lis-db
         */
        Repository<Patient> patientRepository =
                new JdbcPatientRepository("jdbc:h2:./data/medat-lis-db");

        PatientService patientService =
                new PatientService(patientRepository);

        /*
         * Add demo patients.
         *
         * Because JDBC persists data, we check first whether the patient
         * already exists. This makes Main.java safe to run multiple times.
         */
        addPatientIfMissing(
                patientService,
                new Patient(1001, "Edgar", "Albert", 43)
        );

        addPatientIfMissing(
                patientService,
                new Patient(1002, "Anna", "Müller", 35)
        );

        addPatientIfMissing(
                patientService,
                new Patient(1003, "John", "Smith", 52)
        );

        addPatientIfMissing(
                patientService,
                new Patient(1004, "Maria", "Smith", 28)
        );

        addPatientIfMissing(
                patientService,
                new Patient(1005, "Thomas", "Weber", 67)
        );

        System.out.println("=== All Patients From Database ===");
        patientService.printAllPatients();

        System.out.println();

        System.out.println("=== Patients Older Than 40 ===");
        patientService.findPatientsOlderThan(40)
                .forEach(System.out::println);

        System.out.println();

        System.out.println("=== Oldest Patient ===");
        patientService.findOldestPatient()
                .ifPresent(System.out::println);

        System.out.println();

        /*
         * Create one sample for the lab-test examples.
         */
        Patient patient = patientService.getPatientByIdOrThrow(1001);

        Sample sample = new Sample(
                3001,
                "LAB-2026-0001",
                patient,
                SampleType.BLOOD,
                LocalDateTime.now()
        );

        System.out.println("=== Sample Information ===");
        sample.printInformation();

        System.out.println();

        /*
         * LESSON 11:
         * Factory Pattern
         */
        System.out.println("=== Factory Pattern Example ===");

        LabTest bloodTest =
                TestFactory.createTest(TestType.BLOOD_COUNT);

        System.out.println("Created test: " + bloodTest.getDisplayName());
        System.out.println("Test code: " + bloodTest.getTestCode());
        System.out.println(bloodTest.analyze(sample));

        System.out.println();

        /*
         * LESSON 12:
         * Strategy Pattern — CRP
         */
        System.out.println("=== Strategy Pattern Example: CRP ===");

        ResultService crpResultService =
                new ResultService(new CrpInterpretationStrategy());

        TestResult crpResult = crpResultService.createResult(
                4001,
                sample,
                "CRP",
                125.0,
                "mg/L"
        );

        crpResult.printInformation();

        System.out.println();

        /*
         * LESSON 12:
         * Strategy Pattern — Hemoglobin
         */
        System.out.println("=== Strategy Pattern Example: Hemoglobin ===");

        ResultService hemoglobinResultService =
                new ResultService(new HemoglobinInterpretationStrategy());

        TestResult hemoglobinResult = hemoglobinResultService.createResult(
                4002,
                sample,
                "HB",
                8.2,
                "g/dL"
        );

        hemoglobinResult.printInformation();

        System.out.println();

        /*
         * LESSON 13:
         * Builder Pattern
         */
        System.out.println("=== Builder Pattern Example ===");

        TestResult manualResult = TestResult.builder()
                .resultId(5001)
                .sample(sample)
                .testCode("GLUCOSE")
                .value(95.0)
                .unit("mg/dL")
                .status(ResultStatus.NORMAL)
                .interpretation("Glucose is within the expected range.")
                .build();

        manualResult.printInformation();
    }

    private static void addPatientIfMissing(PatientService patientService,
                                            Patient patient) {

        boolean alreadyExists = patientService
                .findPatientById(patient.getPatientId())
                .isPresent();

        if (!alreadyExists) {
            patientService.addPatient(patient);
        }
    }
}