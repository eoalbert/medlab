package com.edgar.persistence;

import com.edgar.network.LabResultRecord;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class LabResultFileWriter {

    private final Path filePath;

    public LabResultFileWriter(String filePath) {
        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("File path must not be empty");
        }

        this.filePath = Path.of(filePath);
    }

    public synchronized void append(LabResultRecord record) {
        if (record == null) {
            throw new IllegalArgumentException("Lab result record must not be null");
        }

        try {
            Path parentDirectory = filePath.getParent();

            if (parentDirectory != null) {
                Files.createDirectories(parentDirectory);
            }

            Files.writeString(
                    filePath,
                    record.toCsvLine() + System.lineSeparator(),
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

        } catch (IOException e) {
            throw new RuntimeException("Could not write lab result to file", e);
        }
    }
}