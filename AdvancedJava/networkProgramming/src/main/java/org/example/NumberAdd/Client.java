package org.example.NumberAdd;
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        try (Socket socket = new Socket("localhost", 8888);
             DataOutputStream out = new DataOutputStream(socket.getOutputStream());
             DataInputStream in = new DataInputStream(socket.getInputStream())) {

            // Handshake
            out.writeUTF("SYN");
            if (in.readUTF().equals("SYN-ACK")) {
                out.writeUTF("ACK");
                System.out.println("Connected to server.");

                // Input Loop
                while (true) {
                    System.out.print("\nEnter first number (or '00' to exit): ");
                    int n1 = scanner.nextInt();
                    System.out.print("Enter second number: ");
                    int n2 = scanner.nextInt();

                    out.writeInt(n1);
                    out.writeInt(n2);

                    int result = in.readInt();
                    System.out.println("Server response (Sum): " + result);
                }
            }
        } catch (Exception e) {
            System.out.println("Connection closed.");
        }
    }
}