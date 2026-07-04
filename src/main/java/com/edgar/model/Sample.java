package com.edgar.model;

import java.time.LocalDateTime;

public class Sample implements Identifiable, Printable {

    private int sampleId;
    private String barcode;
    private Patient patient;
    private SampleType sampleType;
    private SampleStatus status;
    private LocalDateTime collectionDate;

    public Sample(int sampleId,
                  String barcode,
                  Patient patient,
                  SampleType sampleType,
                  LocalDateTime collectionDate) {

        if (sampleId <= 0) {
            throw new IllegalArgumentException("Sample ID must be positive");
        }

        if (barcode == null || barcode.isBlank()) {
            throw new IllegalArgumentException("Barcode must not be empty");
        }

        if (patient == null) {
            throw new IllegalArgumentException("Patient must not be null");
        }

        if (sampleType == null) {
            throw new IllegalArgumentException("Sample type must not be null");
        }

        if (collectionDate == null) {
            throw new IllegalArgumentException("Collection date must not be null");
        }

        this.sampleId = sampleId;
        this.barcode = barcode;
        this.patient = patient;
        this.sampleType = sampleType;
        this.collectionDate = collectionDate;
        this.status = SampleStatus.COLLECTED;
    }

    public int getSampleId() {
        return sampleId;
    }

    @Override
    public int getId() {
        return sampleId;
    }

    public String getBarcode() {
        return barcode;
    }

    public Patient getPatient() {
        return patient;
    }

    public SampleType getSampleType() {
        return sampleType;
    }

    public SampleStatus getStatus() {
        return status;
    }

    public LocalDateTime getCollectionDate() {
        return collectionDate;
    }

    public void markAsReceived() {
        this.status = SampleStatus.RECEIVED;
    }

    public void markAsInAnalysis() {
        this.status = SampleStatus.IN_ANALYSIS;
    }

    public void markAsCompleted() {
        this.status = SampleStatus.COMPLETED;
    }

    public void rejectSample() {
        this.status = SampleStatus.REJECTED;
    }

    @Override
    public void printInformation() {
        System.out.println("Sample ID: " + sampleId);
        System.out.println("Barcode: " + barcode);
        System.out.println("Patient: " + patient);
        System.out.println("Type: " + sampleType);
        System.out.println("Status: " + status);
        System.out.println("Collection date: " + collectionDate);
    }

    @Override
    public String toString() {
        return "Sample " + barcode + " (" + sampleType + ", " + status + ")";
    }
}