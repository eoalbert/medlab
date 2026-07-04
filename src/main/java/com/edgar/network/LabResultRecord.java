package com.edgar.network;

public record LabResultRecord(
        String barcode,
        String testCode,
        double value,
        String unit
) {

    public LabResultRecord {
        if (barcode == null || barcode.isBlank()) {
            throw new IllegalArgumentException("Barcode must not be empty");
        }

        if (testCode == null || testCode.isBlank()) {
            throw new IllegalArgumentException("Test code must not be empty");
        }

        if (unit == null || unit.isBlank()) {
            throw new IllegalArgumentException("Unit must not be empty");
        }
    }

    public static LabResultRecord fromMessage(String message) {
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("Message must not be empty");
        }

        String[] parts = message.split("\\|");

        if (parts.length != 4) {
            throw new IllegalArgumentException(
                    "Invalid message format. Expected: barcode|testCode|value|unit"
            );
        }

        String barcode = parts[0];
        String testCode = parts[1];
        double value = Double.parseDouble(parts[2]);
        String unit = parts[3];

        return new LabResultRecord(barcode, testCode, value, unit);
    }

    public String toCsvLine() {
        return barcode + "," + testCode + "," + value + "," + unit;
    }
}