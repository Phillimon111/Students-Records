package com.bankingsystem;

import java.time.LocalDate;

public class Loans {
    private String loanAccount;
    private int loanAmount;
    private LocalDate loanDate;
    private double loanBalance;

    public Loans(String loanAccount, int loanAmount, LocalDate loanDate, double loanBalance) {
        this.loanAccount = loanAccount;
        this.loanAmount = loanAmount;
        this.loanDate = loanDate;
        this.loanBalance = loanBalance;
    }

    public String getLoanAccount() {
        return loanAccount;
    }

    public void setLoanAccount(String loanAccount) {
        this.loanAccount = loanAccount;
    }

    public int getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(int loanAmount) {
        this.loanAmount = loanAmount;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(LocalDate loanDate) {
        this.loanDate = loanDate;
    }

    public double getLoanBalance() {
        return loanBalance;
    }

    public void setLoanBalance(double loanBalance) {
        this.loanBalance = loanBalance;
    }
}
