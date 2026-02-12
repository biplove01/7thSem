package org.example.Part1.Q8;

abstract class Bank {
    abstract int getRateOfInterest();
}

class SBI extends Bank {
    int getRateOfInterest() { return 7; }
}

class NIC extends Bank {
    int getRateOfInterest() { return 8; }
}

public class AbstractClass {
    public static void main(String[] args) {
        Bank b = new SBI();
        System.out.println("Rate of Interest: " + b.getRateOfInterest() + "%");
    }
}

