package org.example.Part1.Q9;

class Outer {
    static String staticMsg = "Static Member";
    String instanceMsg = "Instance Member";

    static class StaticNested {
        void display() {
            System.out.println("Accessing: " + staticMsg);
            // System.out.println(instanceMsg); // Error: Cannot access non-static
        }
    }
}

public class StaticNested {
    public static void main(String[] args) {
        Outer.StaticNested nested = new Outer.StaticNested();
        nested.display();
    }
}
