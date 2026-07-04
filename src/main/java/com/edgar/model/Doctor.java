package com.edgar.model;

public class Doctor extends Person {

    private int doctorId;
    private String specialization;

    public Doctor(int doctorId,
                  String firstName,
                  String lastName,
                  String specialization) {

        super(firstName, lastName);

        this.doctorId = doctorId;
        this.specialization = specialization;

    }

    public void printInformation() {

        System.out.println("Doctor ID: " + doctorId);

        printName();

        System.out.println("Specialization: " + specialization);

    }

}