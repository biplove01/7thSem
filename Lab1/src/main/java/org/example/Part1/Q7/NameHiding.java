package org.example.Part1.Q7;

class Base {
    int value = 10;
}

class Derived extends Base {
    int value = 20;

    void display() {
        System.out.println("Child value: " + value);
        System.out.println("Parent value (using super): " + super.value);
    }
}

public class NameHiding {
    public static void main(String[] args) {
        new Derived().display();
    }
}
