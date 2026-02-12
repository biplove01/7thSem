package org.example.Part1.Q7;

class Parent {
    Parent(String msg) {
        System.out.println("Parent Constructor: " + msg);
    }
}

class Child extends Parent {
    Child() {
        super("Calling from Child");
        System.out.println("Child Constructor executed.");
    }
}

public class SuperConstructor {
    public static void main(String[] args) {
        new Child();
    }
}
