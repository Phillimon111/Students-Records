package com.bankingsystem;

public abstract class BankAccount extends Account {    //Everything between { and the closing } on line 30 is the class
                                                        //abstract class is a blueprint that cannot be used directly — it exists only to be extended by other classes.
    private static int totalAccounts = 0;

    protected  double balance;

    public BankAccount(String nameOfAccount, long accountNumber, double balance) {
        super (nameOfAccount, accountNumber);// parameter to access only this fields. Way to access, without it it won't access
        this.balance = balance; // Declare because it's not in Account
        totalAccounts++; //
    }
    @Override //   Different account types behave differently. deposit in a savings account adds to balance. In a loan account it would reduce debt. Same method name, different behaviour — that's the point.
    public String getAccountType() {
        return "Bank Account";
    }

    public double getBalance() {
        return balance;
    }

    public static int getTotalAccounts() {
        return totalAccounts;
    }

    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);

}



