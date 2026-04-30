package com.bankingsystem;

public class Savings {

    private String nameOfAccount;
    private long accountNumber;
    private double balance;
    private double dailyLimit;

    public Savings(String nameOfAccount, long accountNumber, double balance, double dailyLimit) {
        this.nameOfAccount = nameOfAccount;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.dailyLimit = dailyLimit;
    }

    public String getNameOfAccount() {
        return nameOfAccount;
    }
    public void setNameOfAccount(String nameOfAccount) {
        this.nameOfAccount = nameOfAccount;
    }
    public long getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
    public double getDailyLimit() {
        return dailyLimit;
    }
    public void setDailyLimit(double dailyLimit) {
        this.dailyLimit = dailyLimit;
    }

}

