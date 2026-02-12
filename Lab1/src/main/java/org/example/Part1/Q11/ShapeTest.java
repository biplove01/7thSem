package org.example.Part1.Q11;

interface Shape {
    double area(double x, double y);
    double perimeter(double x, double y);
}

class Rectangle implements Shape {
    double length;
    double width;

    // Overriding interface methods
    public double area(double x, double y) {
        this.length = x;
        this.width = y;
        return length * width;
    }

    public double perimeter(double x, double y) {
        this.length = x;
        this.width = y;
        return 2 * (length + width);
    }
}

public class ShapeTest {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();

        double a = rect.area(10.5, 5.0);
        double p = rect.perimeter(10.5, 5.0);

        System.out.println("Rectangle Area: " + a);
        System.out.println("Rectangle Perimeter: " + p);
    }
}
