package org.example.Part1.Q6;

class Student {
    int roll_no;

    void readRoll(int r) {
        roll_no = r;
    }

    void displayRoll() {
        System.out.println("Roll No: " + roll_no);
    }
}

class Test extends Student {
    int mark1, mark2;

    void readMarks(int m1, int m2) {
        mark1 = m1;
        mark2 = m2;
    }

    void displayMarks() {
        System.out.println("Marks 1: " + mark1);
        System.out.println("Marks 2: " + mark2);
    }
}

class Result extends Test {
    int total;

    void calculate() {
        total = mark1 + mark2;
    }

    void displayTotal() {
        System.out.println("Total Marks: " + total);
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        Result res = new Result();

        res.readRoll(101);
        res.readMarks(85, 92);
        res.calculate();

        res.displayRoll();
        res.displayMarks();
        res.displayTotal();
    }
}