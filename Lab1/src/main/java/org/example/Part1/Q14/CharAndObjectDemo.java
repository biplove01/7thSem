package org.example.Part1.Q14;

import java.io.*;
import java.util.Scanner;

// i) Serialization Class
class User implements Serializable {
    String name;
    User(String n) { this.name = n; }
}

public class CharAndObjectDemo {
    public static void main(String[] args) throws Exception {
        // h) Read from keyboard and g) write to file using FileWriter
        Scanner sc = new Scanner(System.in);
        FileWriter fw = new FileWriter("chars.txt");
        System.out.println("Enter text to save to file:");
        fw.write(sc.nextLine());
        fw.close();

        // f) Read from file using FileReader
        FileReader fr = new FileReader("chars.txt");
        int ch;
        while ((ch = fr.read()) != -1) System.out.print((char) ch);
        fr.close();
        System.out.println("\n--- Char Read Done ---");

        // i) Serialization
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("user.ser"));
        oos.writeObject(new User("Biplove"));
        oos.close();

        // i) Deserialization
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("user.ser"));
        User u = (User) ois.readObject();
        System.out.println("Deserialized User: " + u.name);
        ois.close();
    }
}
