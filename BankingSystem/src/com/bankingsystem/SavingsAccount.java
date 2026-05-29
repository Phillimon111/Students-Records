package com.bankingsystem;

public class SavingsAccount extends BankAccount {

    private double dailyLimit;

    public SavingsAccount(String nameOfAccount, long accountNumber, double balance, double dailyLimit) {
        super(nameOfAccount, accountNumber, balance);
        this.dailyLimit = dailyLimit;
    }
    public double getDailyLimit() {
        return dailyLimit;
    }
    @Override
    public void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount + " | New balance: " + balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > dailyLimit) {
            System.out.println("Exceeds daily limit of " + dailyLimit);
        } else if (amount > balance) {
            System.out.println("Insufficient funds");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount + " | New balance: " + balance);
        }
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }


}
