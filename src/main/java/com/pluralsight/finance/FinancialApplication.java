package com.pluralsight.finance;

import com.pluralsight.*;

public class FinancialApplication {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("Pam", "123", 12500);
        Valuable account2 = new BankAccount("Gary", "456", 1500);
        account1.deposit(100);
        // this doesn't work because valuable doesn't know about a method calleddeposit
        // so you have to cast it
        // account2.deposit(100);
        ((BankAccount) account2).deposit(100);
    }
}
