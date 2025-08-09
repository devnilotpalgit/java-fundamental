package com.javacrashcourse.oop.encapsulation;

public class Bank {
    private String accHolder;
    private double balance;
    private String accNumber;

    //constructor
    public Bank(String accountHolder, String accountNumber, double initialBalance){
        this.accHolder = accountHolder;
        this.accNumber = accountNumber;
        setBalance(initialBalance);
    }

    //getters (read-only)
    public String getAccHolder(){
        return accHolder;
    }
    public String getAccNumber(){
        return accNumber;
    }
    public double getBalance(){
        return balance;
    }

    //setter
    public void setBalance(double balance){
        if(balance>=0){
            this.balance = balance;
        }else{
            System.out.println("balance can not be negative, balance is set to zero");
            this.balance = 0;
        }
    }

    //controlled access to balance
    public void deposit(double amount){
        if(amount>0 && amount<=25000){
            balance+=amount;
            System.out.println("amount added: " + amount);
        }else {
            System.out.println("invalid deposit amount");
        }
    }

    public void withdrawal(double amount){
        if(amount<=balance && amount>=0){
            balance-= amount;
            System.out.println("amount withdrew: " + amount);
        } else {
            System.out.println("invalid withdrawal amount");
        }
    }
}
