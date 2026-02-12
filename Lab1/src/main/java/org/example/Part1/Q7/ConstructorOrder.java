package org.example.Part1.Q7;

class A {
    A() { System.out.println("Constructor A (Top)"); }
}

class B extends A {
    B() { System.out.println("Constructor B (Middle)"); }
}

class C extends B {
    C() { System.out.println("Constructor C (Bottom)"); }
}


public class ConstructorOrder {
    public static void main(String[] args) {
        new C();
        // Output order: A -> B -> C
    }
}