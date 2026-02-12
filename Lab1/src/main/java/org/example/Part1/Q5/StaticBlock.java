package org.example.Part1.Q5;

public class StaticBlock {
    static int val;

    static {
        val = 100;
        System.out.println("Static block executed.");
    }

    public static void main(String[] args) {
        System.out.println("Value of val: " + val);
    }
}
