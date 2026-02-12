package org.example.LoginSystem;

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(5000);
        System.out.println("[SERVER] Started. Waiting for client...");

        while (true) {
            try (Socket socket = server.accept();
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

                String username = in.readLine();
                String password = in.readLine();

                System.out.println("[SERVER] Attempt: " + username);

                if (DatabaseManager.authenticate(username, password)) {
                    out.println("SUCCESS");
                } else {
                    out.println("FAILURE");
                }
            }
        }
    }
}
