package com.edgar.network;

import com.edgar.repository.JdbcLabResultRepository;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MultiClientLabResultServer {

    private static final int PORT = 5000;
    private static final int THREAD_POOL_SIZE = 5;

    private static final String JDBC_URL =
            "jdbc:h2:./data/medat-lis-db";

    public static void main(String[] args) {

        ExecutorService executorService =
                Executors.newFixedThreadPool(THREAD_POOL_SIZE);

        JdbcLabResultRepository labResultRepository =
                new JdbcLabResultRepository(JDBC_URL);

        System.out.println("Multi-client LIS server starting on port " + PORT + "...");
        System.out.println("Using H2 database: " + JDBC_URL);
        System.out.println("Waiting for lab analyzer connections...");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            while (true) {
                Socket clientSocket = serverSocket.accept();

                System.out.println("Analyzer connected: "
                        + clientSocket.getInetAddress());

                ClientHandler clientHandler =
                        new ClientHandler(clientSocket, labResultRepository);

                executorService.submit(clientHandler);
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        } finally {
            executorService.shutdown();
        }
    }
}