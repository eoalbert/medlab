package com.edgar.network;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LabDeviceLoadTestClient {

    private static final String HOST = "localhost";
    private static final int PORT = 5000;
    private static final int CLIENT_COUNT = 20;

    public static void main(String[] args) {

        ExecutorService executorService =
                Executors.newFixedThreadPool(10);

        for (int i = 1; i <= CLIENT_COUNT; i++) {
            int clientNumber = i;

            executorService.submit(() -> sendResult(clientNumber));
        }

        executorService.shutdown();
    }

    private static void sendResult(int clientNumber) {
        String barcode = "LAB-2026-" + String.format("%04d", clientNumber);
        String message = barcode + "|CRP|" + (10.0 + clientNumber) + "|mg/L";

        try (Socket socket = new Socket(HOST, PORT);
             PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader input = new BufferedReader(
                     new InputStreamReader(socket.getInputStream())
             )) {

            output.println(message);

            String response = input.readLine();

            System.out.println("Client " + clientNumber + " received: " + response);

        } catch (Exception e) {
            System.out.println("Client " + clientNumber + " error: " + e.getMessage());
        }
    }
}