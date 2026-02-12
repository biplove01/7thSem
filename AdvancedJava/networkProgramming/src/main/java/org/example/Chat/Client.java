package org.example.Chat;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5000)) {
            System.out.println("Connected to server.");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner scanner = new Scanner(System.in);

            // Thread to read messages from server
            Thread receiveThread = new Thread(() -> {
                try {
                    String msg;
                    while ((msg = in.readLine()) != null) {
                        System.out.println("\nServer: " + msg);
                        System.out.print("Client: ");
                    }
                } catch (IOException e) {
                    System.out.println("Disconnected.");
                }
            });
            receiveThread.start();

            // Main thread for sending messages
            System.out.print("Client: ");
            while (scanner.hasNextLine()) {
                String msg = scanner.nextLine();
                out.println(msg);
                System.out.print("Client: ");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}