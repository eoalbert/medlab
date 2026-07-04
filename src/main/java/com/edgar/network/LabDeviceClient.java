package com.edgar.network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class LabDeviceClient {

    private static final String HOST = "localhost";
    private static final int PORT = 5000;

    public static void main(String[] args) {

        String labResultMessage = createMessageFromArgs(args);

        try (Socket socket = new Socket(HOST, PORT);
             PrintWriter output = new PrintWriter(
                     socket.getOutputStream(),
                     true
             );
             BufferedReader input = new BufferedReader(
                     new InputStreamReader(socket.getInputStream())
             )) {

            System.out.println("Connected to LIS server.");

            output.println(labResultMessage);

            System.out.println("Sent result:");
            System.out.println(labResultMessage);

            String response = input.readLine();

            System.out.println("Server response:");
            System.out.println(response);

        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }

    private static String createMessageFromArgs(String[] args) {
        if (args.length == 4) {
            return args[0] + "|" + args[1] + "|" + args[2] + "|" + args[3];
        }

        return "LAB-2026-0001|CRP|125.0|mg/L";
    }
}