package org.example.Part1.Q14;
import java.io.*;

public class ByteStreamDemo {
    public static void main(String[] args) {

        // a & b) Write/Read Text via Byte Stream
        try (FileOutputStream out = new FileOutputStream("test.txt")) {
            out.write("Hello Java IO".getBytes());
        } catch (IOException e) { System.out.println("Error: " + e); }

        try (FileInputStream in = new FileInputStream("test.txt")) {
            int i;
            while ((i = in.read()) != -1) System.out.print((char) i);
            System.out.println("\n--- Task A & B Done ---");
        } catch (IOException e) { System.out.println("Error: " + e); }

        // c) Image Copy (Wrap in its own try/catch so it doesn't crash the whole app)
        try (FileInputStream imgIn = new FileInputStream("input.jpg");
             FileOutputStream imgOut = new FileOutputStream("output.jpg")) {
            byte[] buffer = new byte[1024];
            int len;
            while ((len = imgIn.read(buffer)) > 0) {
                imgOut.write(buffer, 0, len);
            }
            System.out.println("Task C: Image Copied.");
        } catch (IOException e) {
            System.out.println("Task C Skip: Put an 'input.jpg' in the folder to test this.");
        }

        // d) Data Streams
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream("data.bin"))) {
            dos.writeInt(500);
            dos.writeDouble(12.34);
            try (DataInputStream dis = new DataInputStream(new FileInputStream("data.bin"))) {
                System.out.println("Task D: " + dis.readInt() + ", " + dis.readDouble());
            }
        } catch (IOException e) { System.out.println("Error: " + e); }

        // e) RandomAccessFile
        try (RandomAccessFile raf = new RandomAccessFile("random.txt", "rw")) {
            raf.writeUTF("Hello World");
            raf.seek(6);
            System.out.println("Task E: " + raf.readUTF());
        } catch (IOException e) { System.out.println("Error: " + e); }
    }
}