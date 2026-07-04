package com.edgar.model;

public class TestResult implements Identifiable, Printable {

    private final int resultId;
    private final Sample sample;
    private final String testCode;
    private final double value;
    private final String unit;
    private final ResultStatus status;
    private final String interpretation;

    private TestResult(Builder builder) {

        if (builder.resultId <= 0) {
            throw new IllegalArgumentException("Result ID must be positive");
        }

        if (builder.sample == null) {
            throw new IllegalArgumentException("Sample must not be null");
        }

        if (builder.testCode == null || builder.testCode.isBlank()) {
            throw new IllegalArgumentException("Test code must not be empty");
        }

        if (builder.unit == null || builder.unit.isBlank()) {
            throw new IllegalArgumentException("Unit must not be empty");
        }

        if (builder.status == null) {
            throw new IllegalArgumentException("Status must not be null");
        }

        if (builder.interpretation == null || builder.interpretation.isBlank()) {
            throw new IllegalArgumentException("Interpretation must not be empty");
        }

        this.resultId = builder.resultId;
        this.sample = builder.sample;
        this.testCode = builder.testCode;
        this.value = builder.value;
        this.unit = builder.unit;
        this.status = builder.status;
        this.interpretation = builder.interpretation;
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override
    public int getId() {
        return resultId;
    }

    public Sample getSample() {
        return sample;
    }

    public String getTestCode() {
        return testCode;
    }

    public double getValue() {
        return value;
    }

    public String getUnit() {
        return unit;
    }

    public ResultStatus getStatus() {
        return status;
    }

    public String getInterpretation() {
        return interpretation;
    }

    @Override
    public void printInformation() {
        System.out.println("Result ID: " + resultId);
        System.out.println("Sample: " + sample.getBarcode());
        System.out.println("Test code: " + testCode);
        System.out.println("Value: " + value + " " + unit);
        System.out.println("Status: " + status);
        System.out.println("Interpretation: " + interpretation);
    }

    @Override
    public String toString() {
        return testCode + ": " + value + " " + unit + " [" + status + "]";
    }

    public static class Builder {

        private int resultId;
        private Sample sample;
        private String testCode;
        private double value;
        private String unit;
        private ResultStatus status;
        private String interpretation;

        public Builder resultId(int resultId) {
            this.resultId = resultId;
            return this;
        }

        public Builder sample(Sample sample) {
            this.sample = sample;
            return this;
        }

        public Builder testCode(String testCode) {
            this.testCode = testCode;
            return this;
        }

        public Builder value(double value) {
            this.value = value;
            return this;
        }

        public Builder unit(String unit) {
            this.unit = unit;
            return this;
        }

        public Builder status(ResultStatus status) {
            this.status = status;
            return this;
        }

        public Builder interpretation(String interpretation) {
            this.interpretation = interpretation;
            return this;
        }

        public TestResult build() {
            return new TestResult(this);
        }
    }
}