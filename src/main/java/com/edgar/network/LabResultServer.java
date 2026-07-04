package com.edgar.network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class LabResultServer {

    private static final int PORT = 5000;

    public static void main(String[] args) {

        System.out.println("Lab Result Server starting on port " + PORT + "...");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Waiting for lab analyzer connection...");

            try (Socket clientSocket = serverSocket.accept();
                 BufferedReader input = new BufferedReader(
                         new InputStreamReader(clientSocket.getInputStream())
                 );
                 PrintWriter output = new PrintWriter(
                         clientSocket.getOutputStream(),
                         true
                 )) {

                System.out.println("Analyzer connected: " + clientSocket.getInetAddress());

                String message = input.readLine();

                System.out.println("Raw message received:");
                System.out.println(message);

                processLabResultMessage(message);

                output.println("ACK: result received");

                System.out.println("Response sent to analyzer.");
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }

    private static void processLabResultMessage(String message) {

        if (message == null || message.isBlank()) {
            System.out.println("Invalid message: empty message");
            return;
        }

        String[] parts = message.split("\\|");

        if (parts.length != 4) {
            System.out.println("Invalid message format.");
            System.out.println("Expected format: barcode|testCode|value|unit");
            return;
        }

        String barcode = parts[0];
        String testCode = parts[1];
        String value = parts[2];
        String unit = parts[3];

        System.out.println("Parsed lab result:");
        System.out.println("Barcode: " + barcode);
        System.out.println("Test code: " + testCode);
        System.out.println("Value: " + value);
        System.out.println("Unit: " + unit);
    }
}