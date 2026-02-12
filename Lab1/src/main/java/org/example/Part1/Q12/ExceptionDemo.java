package org.example.Part1.Q12;

import java.io.IOException;

// f) Custom Exception Class
class InvalidAmountException extends Exception {
    InvalidAmountException(String s) {
        super(s);
    }
}

public class ExceptionDemo {

    // e) Using 'throws' keyword
    static void checkFile() throws IOException {
        throw new IOException("File not found at source.");
    }

    // d) Using 'throw' keyword
    static void validateAge(int age) {
        if (age < 18) {
            throw new ArithmeticException("Age invalid for voting.");
        }
    }

    public static void main(String[] args) {
        // a) try, catch, finally
        System.out.println("A: Try-Catch-Finally");
        try {
            int result = 10 / 2;
            System.out.println("Result: " + result);
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            System.out.println("Cleanup successful.\n");
        }

        // b) Multiple catch blocks
        System.out.println("B: Multiple Catch ");
        try {
            int[] arr = new int[2];
            arr[5] = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Math Error: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Error: " + e.getMessage());
        }

        // c) Nested try
        System.out.println("\nC: Nested Try ");
        try {
            try {
                int conversion = Integer.parseInt("XYZ");
            } catch (NumberFormatException e) {
                System.out.println("Inner Catch: Invalid string to int.");
            }
            int divideByZero = 5 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Outer Catch: Math error.");
        }

        // d) Throw demonstration
        System.out.println("\nD: Throw ");
        try {
            validateAge(15);
        } catch (ArithmeticException e) {
            System.out.println("Caught Throw: " + e.getMessage());
        }

        // e) Throws demonstration
        System.out.println("\nE: Throws ");
        try {
            checkFile();
        } catch (IOException e) {
            System.out.println("Caught Throws: " + e.getMessage());
        }

        // f) Custom Exception
        System.out.println("\nF: Custom Exception ");
        try {
            throw new InvalidAmountException("Balance cannot be zero.");
        } catch (InvalidAmountException e) {
            System.out.println("Caught Custom: " + e.getMessage());
        }
    }
}
