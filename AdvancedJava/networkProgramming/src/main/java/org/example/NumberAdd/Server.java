package org.example.NumberAdd;
import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(8888);
        System.out.println("Server ready...");

        try (Socket clientSocket = serverSocket.accept();
             DataInputStream in = new DataInputStream(clientSocket.getInputStream());
             DataOutputStream out = new DataOutputStream(clientSocket.getOutputStream())) {

            // Handshake
            if (in.readUTF().equals("SYN")) {
                out.writeUTF("SYN-ACK");
                if (in.readUTF().equals("ACK")) {
                    System.out.println("Handshake complete. Awaiting data...");

                    // Persistent Communication Loop
                    while (true) {
                        try {
                            int num1 = in.readInt();
                            int num2 = in.readInt();
                            int sum = num1 + num2;

                            out.writeInt(sum);
                            System.out.println("Processed: " + num1 + " + " + num2 + " = " + sum);
                        } catch (EOFException e) {
                            System.out.println("Client disconnected.");
                            break;
                        }
                    }
                }
            }
        } finally {
            serverSocket.close();
        }
    }
}