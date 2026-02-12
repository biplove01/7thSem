package org.example.Part1.Q2;

class Money {
    int rupee;
    int paisa;

    void setMoney(int r, int p) {
        rupee = r;
        paisa = p;
    }

    void displayMoney() {
        System.out.println(rupee + " Rupee, " + paisa + " Paisa");
    }

    void addMoney(Money m1, Money m2) {
        int totalPaisa = m1.paisa + m2.paisa;
        this.rupee = m1.rupee + m2.rupee + (totalPaisa / 100);
        this.paisa = totalPaisa % 100;
    }
}

public class MoneyTest {
    public static void main(String[] args) {
        Money m1 = new Money();
        Money m2 = new Money();
        Money m3 = new Money();

        m1.setMoney(5, 75);
        m2.setMoney(7, 30);

        m3.addMoney(m1, m2);

        System.out.print("m1: "); m1.displayMoney();
        System.out.print("m2: "); m2.displayMoney();

        System.out.print("Result: ");
        System.out.print(m1.rupee + " Rupee, " + m1.paisa + " Paisa + ");
        System.out.print(m2.rupee + " Rupee, " + m2.paisa + " Paisa = ");
        m3.displayMoney();
    }
}