package org.example.Part1.Q5;

final class Parent {
    final int MAX_SPEED = 120;

    final void show() {
        System.out.println("Final method in final class.");
    }
}

public class FinalKeyDemo {
    public static void main(String[] args) {
        Parent p = new Parent();
        p.show();
    }
}
