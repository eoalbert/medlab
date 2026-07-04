package com.edgar.network;

import com.edgar.repository.JdbcLabResultRepository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {

    private final Socket clientSocket;
    private final JdbcLabResultRepository labResultRepository;

    public ClientHandler(Socket clientSocket,
                         JdbcLabResultRepository labResultRepository) {

        if (clientSocket == null) {
            throw new IllegalArgumentException("Client socket must not be null");
        }

        if (labResultRepository == null) {
            throw new IllegalArgumentException("Lab result repository must not be null");
        }

        this.clientSocket = clientSocket;
        this.labResultRepository = labResultRepository;
    }

    @Override
    public void run() {
        try (Socket socket = clientSocket;
             BufferedReader input = new BufferedReader(
                     new InputStreamReader(socket.getInputStream())
             );
             PrintWriter output = new PrintWriter(
                     socket.getOutputStream(),
                     true
             )) {

            System.out.println("Handling client on thread: "
                    + Thread.currentThread().getName());

            String message = input.readLine();

            System.out.println("Raw message received:");
            System.out.println(message);

            try {
                LabResultRecord record = LabResultRecord.fromMessage(message);

                labResultRepository.save(record);

                int totalResults = labResultRepository.countResults();

                output.println("ACK: result stored in H2. Total results: " + totalResults);

                System.out.println("Stored in H2: " + record);
                System.out.println("Total results in database: " + totalResults);

            } catch (IllegalArgumentException e) {
                output.println("NACK: " + e.getMessage());
                System.out.println("Invalid message: " + e.getMessage());
            }

        } catch (IOException e) {
            System.out.println("Client handling error: " + e.getMessage());
        }
    }
}