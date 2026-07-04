package com.edgar.model;

public class Patient extends Person implements Identifiable {

    private int patientId;
    private int age;

    public Patient(int patientId,
                   String firstName,
                   String lastName,
                   int age) {

        super(firstName, lastName);

        if (patientId <= 0) {
            throw new IllegalArgumentException("Patient ID must be positive");
        }

        if (age < 0 || age > 130) {
            throw new IllegalArgumentException("Age must be between 0 and 130");
        }

        this.patientId = patientId;
        this.age = age;
    }

    public int getPatientId() {
        return patientId;
    }

    public int getAge() {
        return age;
    }

    @Override
    public void printInformation() {
        System.out.println("Patient ID: " + patientId);
        printName();
        System.out.println("Age: " + age);
    }

    @Override
    public int getId() {
        return patientId;
    }

    @Override
    public String toString() {
        return getFirstName() + " " + getLastName() + " (ID: " + patientId + ")";
    }
}