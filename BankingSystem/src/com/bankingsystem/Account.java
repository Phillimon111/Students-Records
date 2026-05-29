package com.bankingsystem;

public abstract class Account {

    protected String nameOfAccount;
    protected final long accountNumber;

    public Account(String nameOfAccount, long accountNumber) {
        this.nameOfAccount = nameOfAccount;
        this.accountNumber = accountNumber;
    }
    public String getNameOfAccount() {
        return nameOfAccount;
    }
    public long getAccountNumber() {
        return accountNumber;
    }

    public abstract String getAccountType();

}
