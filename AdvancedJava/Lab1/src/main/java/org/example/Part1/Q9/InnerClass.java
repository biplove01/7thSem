package org.example.Part1.Q9;

class Bank {
    private String bankName = "Global Bank";

    class Account {
        void showBank() {
            System.out.println("Account belongs to: " + bankName);
        }
    }
}

public class InnerClass {
    public static void main(String[] args) {
        Bank myBank = new Bank();
        Bank.Account myAccount = myBank.new Account();
        myAccount.showBank();
    }
}

