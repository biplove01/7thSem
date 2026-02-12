package org.example.Part1.Q8;

class Shape {
    void area() { System.out.println("Area formula varies"); }
}

class Rectangle extends Shape {
    void area() { System.out.println("Rectangle Area: Length * Breadth"); }
}

class Triangle extends Shape {
    void area() { System.out.println("Triangle Area: 0.5 * Base * Height"); }
}

public class RuntimePolymorphism {
    public static void main(String[] args) {
        Shape s;
        s = new Rectangle();
        s.area();

        s = new Triangle();
        s.area();
    }
}

