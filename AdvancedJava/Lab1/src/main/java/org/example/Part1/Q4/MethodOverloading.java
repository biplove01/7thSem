package org.example.Part1.Q4;

class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

public class MethodOverloading {
    public static void main(String[] args) {
        Calculator obj = new Calculator();
        System.out.println("Sum of 2 ints: " + obj.add(5, 10));
        System.out.println("Sum of 3 ints: " + obj.add(5, 10, 15));
        System.out.println("Sum of 2 doubles: " + obj.add(5.5, 2.2));
    }
}
