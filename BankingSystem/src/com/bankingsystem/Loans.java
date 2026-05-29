package com.bankingsystem;

import java.time.LocalDate;

public class Loans extends BankAccount {

    private final double originalLoanAmount;  // final — original amount never changes
    private LocalDate loanDate;

    public Loans(String nameOfAccount, long accountNumber, double loanAmount, LocalDate loanDate) {
        super(nameOfAccount, accountNumber, loanAmount);  // balance = outstanding debt
        this.originalLoanAmount = loanAmount;
        this.loanDate = loanDate;
    }

    public double getOriginalLoanAmount() {
        return originalLoanAmount;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(LocalDate loanDate) {
        this.loanDate = loanDate;
    }

    @Override
    public void deposit(double amount) {
        // Paying off the loan reduces outstanding debt
        if (amount >= balance) {
            balance = 0;
            System.out.println("Loan fully paid off!");
        } else {
            balance = balance - amount;
            System.out.println("Payment: " + amount + " | Remaining debt: " + balance);
        }
    }

    @Override
    public void withdraw(double amount) {
        // Borrowing more increases debt
        balance = balance + amount;
        System.out.println("Borrowed: " + amount + " | Total debt: " + balance);
    }

    @Override
    public String getAccountType() {
        return "Loan Account";
    }
}