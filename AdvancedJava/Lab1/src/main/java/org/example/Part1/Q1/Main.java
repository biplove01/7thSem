package org.example.Part1.Q1;

class Box {
    double length;
    double breadth;
    double height;

    void printDimensions() {
        System.out.println("Dimensions: " + length + " x " + breadth + " x " + height);
    }

    void printVolume() {
        double volume = length * breadth * height;
        System.out.println("Volume: " + volume);
    }
}

public class Main {
    public static void main(String[] args) {
        // First Object
        Box box1 = new Box();
        box1.length = 10;
        box1.breadth = 5;
        box1.height = 2;
        box1.printDimensions();
        box1.printVolume();

        // Second Object
        Box box2 = new Box();
        box2.length = 15.5;
        box2.breadth = 10;
        box2.height = 8;
        box2.printDimensions();
        box2.printVolume();
    }
}