package com.edgar.labtest;

public class TestFactory {

    public static LabTest createTest(TestType testType) {

        if (testType == null) {
            throw new IllegalArgumentException("Test type must not be null");
        }

        return switch (testType) {
            case BLOOD_COUNT -> new BloodCountTest();
            case PCR -> new PcrTest();
            case URINE_ANALYSIS -> new UrineAnalysisTest();
        };
    }
}