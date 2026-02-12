package org.example.Part1.Q8;

interface Printable {
    void print();
}

interface Showable {
    void show();
}

class Document implements Printable, Showable {
    public void print() {
        System.out.println("Printing Document...");
    }

    public void show() {
        System.out.println("Showing Preview...");
    }
}

public class Interfaces {
    public static void main(String[] args) {
        Document doc = new Document();
        doc.print();
        doc.show();
    }
}

