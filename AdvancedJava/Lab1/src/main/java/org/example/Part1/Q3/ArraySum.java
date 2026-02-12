package org.example.Part1.Q3;

public class ArraySum {
    public static void main(String[] args) {
        int[] numbers = new int[15];
        for (int i = 0; i < 15; i++) {
            numbers[i] = i + 1;
        }
        int sum = numbers[2] + numbers[14];
        System.out.println("Sum of 3rd and last element: " + sum);
    }
}