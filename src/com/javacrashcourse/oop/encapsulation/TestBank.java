package com.javacrashcourse.oop.encapsulation;

public class TestBank {
    public static void main(String[] args) {
        Bank account1 = new Bank("Nilotpal", "1234xyz", 5000);
        System.out.println("name of account holder: " +account1.getAccHolder());
        System.out.println("account no: " +account1.getAccNumber());
        System.out.println("initial balance: " +account1.getBalance());

        account1.deposit(4000);
        account1.deposit(1000);
        System.out.println("final balance: " + account1.getBalance());

    }
}
